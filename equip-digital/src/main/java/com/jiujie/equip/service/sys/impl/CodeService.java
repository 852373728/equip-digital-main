package com.jiujie.equip.service.sys.impl;


import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.common.base.CaseFormat;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.jiujie.equip.annotation.EnumCodeInfo;
import com.jiujie.equip.entity.CodeEntity;
import com.jiujie.equip.enumerate.CodeModifyStatusEnum;
import com.jiujie.equip.exception.MyBusinessException;
import com.jiujie.equip.mapper.CodeMapper;
import com.jiujie.equip.service.sys.ICodeService;
import com.jiujie.equip.util.BeanCopy;
import com.jiujie.equip.util.Constant;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.util.ResponseResult;
import com.jiujie.equip.vo.BaseVO;
import com.jiujie.equip.vo.sys.CodeVO;
import com.jiujie.equip.vo.sys.CodeVOExt;
import com.jiujie.equip.vo.sys.EnumVO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.reflections.Reflections;
import org.reflections.util.ClasspathHelper;
import org.reflections.util.ConfigurationBuilder;
import org.reflections.util.FilterBuilder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 码表 接口实现类
 *
 * @author cjq
 * created on  2020/08/18
 */
@Service
@Slf4j
@Transactional(rollbackFor = Exception.class)
public class CodeService extends ServiceImpl<CodeMapper, CodeEntity> implements ICodeService {

    private static final String MAPPER_NAMESPACE = "com.jiujie.wms.sys.sqlmapper.CodeMapper";

    private static final String TYPE_CODE_SUFFIX_DISTINCT = ":DISTINCT";

    private static final String ENUM_CLASS_LIST_CACHE = "enumCache";

    @Override
    public PageCondition<CodeVOExt, CodeVOExt> getCodePage(PageCondition<CodeVOExt, CodeVOExt> page) {
        CodeVOExt condition = page.getCondition();
        page = baseMapper.findCodeList(page);

        List<CodeVOExt> list = page.getRecords();
        if (list.size() == 0) {
            List<EnumVO> enumList = getEnumList(condition.getTypeCode());
            list = enumList.stream().map(vo -> {
                CodeVOExt codeVO = BeanCopy.copyToNewBean(vo, CodeVOExt.class);
                codeVO.setTypeCode(condition.getTypeCode());
                codeVO.setTypeName(getEnumCodeInfo(condition.getTypeCode()).typeName());
                codeVO.setConfigCode(vo.getCode());
                codeVO.setConfigName(vo.getName());
                return codeVO;
            }).collect(Collectors.toList());
        }
        page.setRecords(list);
        return page;
    }

    @Override
    public PageCondition<EnumVO, CodeVOExt> getEnumPage(PageCondition<EnumVO, CodeVOExt> page) throws MyBusinessException {
        CodeVOExt condition = page.getCondition();
        List<EnumVO> list = getEnumList(condition.getTypeCode());
        page.setTotal(list.size());

        page.setRecords(list);
        return page;
    }

    @Override
    public PageCondition<CodeVOExt, CodeVOExt> getCodeGroupPage(PageCondition<CodeVOExt, CodeVOExt> page) {
        Map<String, Object> params = Maps.newHashMap();
        CodeVOExt condition = page.getCondition();
        params.put("condition", condition);
        List<CodeVOExt> groupList = baseMapper.findCodeGroupList(params);
        List<CodeVOExt> codeList = findCodeList();
        List<ModifyCode> modifyCodeList = getModifiedCodeList(codeList);

        List<CodeVOExt> addList = modifyCodeList.stream().filter(modifyCode -> modifyCode.getModifyStatus().equals(CodeModifyStatusEnum.ADD))
                .map(vo -> {
                    CodeVOExt newCode = new CodeVOExt();
                    newCode.setId(vo.getTypeCode());
                    newCode.setModifyStatus(vo.getModifyStatus().getCode());
                    newCode.setTypeCode(vo.getTypeCode());
                    newCode.setTypeName(vo.getTypeName());
                    return newCode;
                })
                .collect(Collectors.toList());

        groupList.forEach(vo -> {
            vo.setIsEnum(isEnum(modifyCodeList, vo));
            vo.setModifyStatus(getMatchStatus(modifyCodeList, vo));
        });
        groupList.addAll(addList);

        Map<String, List<CodeVO>> codeGroupMap = getCodeGroupMap(codeList);
        groupList.forEach(vo -> vo.setCodeList(codeGroupMap.get(vo.getTypeCode())));

        groupList = groupList.stream().sorted(Comparator.comparing(CodeVOExt::getModifyStatus)).collect(Collectors.toList());

        page.setTotal(groupList.size());
        page.setRecords(groupList);
        return page;
    }

    private String isEnum(List<ModifyCode> modifyCodeList, CodeVOExt vo) {
        return modifyCodeList.stream().anyMatch(modifyCode -> modifyCode.getTypeCode().equals(vo.getTypeCode())) ? Constant.YES : Constant.NO;
    }

    private String getMatchStatus(List<ModifyCode> modifyCodeList, CodeVOExt codeVO) {
        ModifyCode modifyCode = modifyCodeList.stream().filter(vo -> vo.getTypeCode().equals(codeVO.getTypeCode())).findFirst()
                .orElse(new ModifyCode(CodeModifyStatusEnum.ENUM_NOT_EXISTS));
        Date yesterday = DateUtils.addDays(new Date(),-1);
        Date now = new Date();
        boolean isChangeRecently = inDateRange(yesterday, now, codeVO.getCreateTs()) || inDateRange(yesterday, now, codeVO.getUpdateTs());
        boolean isChanging = modifyCode.getModifyStatus().equals(CodeModifyStatusEnum.UPDATE) || modifyCode.getModifyStatus().equals(CodeModifyStatusEnum.ADD);
        if (!isChanging && isChangeRecently) {
            modifyCode.setModifyStatus(CodeModifyStatusEnum.GENERATED);
        }
        return modifyCode.getModifyStatus().getCode();
    }

    public static boolean inDateRange(Date startDate, Date endDate, Date date) {
        if (startDate != null && endDate != null && date != null) {
            return (startDate.before(date) || startDate.equals(date)) && (endDate.after(date) || endDate.equals(date));
        } else {
            return false;
        }
    }

    @Override
    public List<CodeVOExt> findCodeList() {
        Map<String, Object> params = Maps.newHashMap();
        params.put("condition", new CodeVOExt());
        return baseMapper.findCodeList(params);
    }

    @Override
    public List<CodeVOExt> findByTypeCode(String typeCode) {
        Map<String, Object> params = Maps.newHashMap();
        params.put("condition", new CodeVOExt());
        params.put("typeCode", typeCode);
        return baseMapper.findCodeList(params);
    }

    @Override
    public CodeVO getCodeByParams(String typeCode, String configName) {
        CodeEntity entity = new LambdaQueryChainWrapper<>(CodeEntity.class).eq(CodeEntity::getTypeCode, typeCode).eq(CodeEntity::getConfigName, configName).one();
        return BeanCopy.copyToNewBean(entity, CodeVO.class);

    }

    @Override
    public String getConfigCodeByParams(String typeCode, String configName) {
        CodeEntity entity = new LambdaQueryChainWrapper<>(CodeEntity.class).eq(CodeEntity::getTypeCode, typeCode).eq(CodeEntity::getConfigName, configName).one();
        if (entity != null) {
            return entity.getConfigCode();
        }
        return "";
    }

    @Override
    public String getConfigNameByParams(String typeCode, String configCode) {
        CodeEntity entity = new LambdaQueryChainWrapper<>(CodeEntity.class).eq(CodeEntity::getTypeCode, typeCode).eq(CodeEntity::getConfigCode, configCode).one();
        if (entity != null) {
            return entity.getConfigName();
        }
        return "";
    }

    @Override
    public void saveCodeList(List<CodeVOExt> list, String currentUserId) {
        List<CodeVOExt> addDataList = list.stream().filter(item -> item.getRowState().equals(BaseVO.RowStateEnum.ADDED.getValue())).collect(Collectors.toList());
        List<CodeVOExt> delDataList = list.stream().filter(item -> item.getRowState().equals(BaseVO.RowStateEnum.DELETED.getValue())).collect(Collectors.toList());
        List<CodeVOExt> updateDataList = Lists.newArrayList(list);
        updateDataList.removeAll(addDataList);
        updateDataList.removeAll(delDataList);

        // 新增
        baseMapper.insert(BeanCopy.createNewList(addDataList, CodeEntity.class));
        // 修改
        baseMapper.updateById(BeanCopy.createNewList(updateDataList, CodeEntity.class));
        // 删除
        baseMapper.deleteByIds(delDataList.stream().map(CodeVOExt::getId).toList());
    }

    @Override
    public Class<?> getEnumClass(String typeCode) {
        for (Class<?> enumerate : getEnumClassList()) {
            EnumCodeInfo enumCodeInfo = enumerate.getAnnotation(EnumCodeInfo.class);
            if (typeCode.equals(getTypeCode(enumerate, enumCodeInfo))) {
                return enumerate;
            }
        }

        return null;
    }

    @Override
    public List<String> getEnumPackageList() {
        Set<String> packageList = Sets.newHashSet();
        for (Class<?> enumerate : getEnumClassList()) {
            packageList.add(enumerate.getName().substring(0, enumerate.getName().lastIndexOf(".")));
        }
        return Lists.newArrayList(packageList);
    }

    @Override
    public Set<Class<?>> getEnumClassList() {
        Set<Class<?>> enumClassList;
        ConfigurationBuilder builder = new ConfigurationBuilder();
        builder.addUrls(ClasspathHelper.forPackage(Constant.PACKAGE_PREFIX));
        builder.filterInputsBy(new FilterBuilder().include(".*enumerate.*"));
        enumClassList = new Reflections(builder).getTypesAnnotatedWith(EnumCodeInfo.class);
        return enumClassList;
    }

    @Override
    public List<EnumVO> getEnumList(String typeCode) {
        for (Class<?> enumerate : getEnumClassList()) {
            EnumCodeInfo enumCodeInfo = enumerate.getAnnotation(EnumCodeInfo.class);
            if (typeCode.equals(getTypeCode(enumerate, enumCodeInfo))) {
                return getEnumList(enumerate);
            }
        }

        throw new MyBusinessException("TYPE_CODE: " + typeCode + " 对应的枚举不存在！");
    }

    @Override
    public List<EnumVO> getEnumList(Class<?> enumerate) {
        return Lists.newArrayList(enumerate.getEnumConstants()).stream().map(item -> {
            EnumVO enumVO = new EnumVO();
            try {
                enumVO.setKey((String) enumerate.getMethod("toString").invoke(item));
                enumVO.setCode((String) enumerate.getMethod("getCode").invoke(item));
                enumVO.setName((String) enumerate.getMethod("getName").invoke(item));
                try {
                    enumVO.setRemark((String) enumerate.getMethod("getRemark").invoke(item));
                } catch (NoSuchMethodException ignored) {
                }
                try {
                    enumVO.setParentCode((String) enumerate.getMethod("getParentCode").invoke(item));
                } catch (NoSuchMethodException ignored) {
                }
            } catch (Exception e) {
                log.error("获取枚举属性失败！枚举：{}", enumerate.getName());
            }
            return enumVO;
        }).collect(Collectors.toList());
    }

    private EnumCodeInfo getEnumCodeInfo(String typeCode) {
        for (Class<?> enumerate : getEnumClassList()) {
            EnumCodeInfo enumCodeInfo = enumerate.getAnnotation(EnumCodeInfo.class);
            if (typeCode.equals(getTypeCode(enumerate, enumCodeInfo))) {
                return enumCodeInfo;
            }
        }

        throw new MyBusinessException("TYPE_CODE: " + typeCode + " 对应的枚举不存在！");
    }


    @Override
    public Boolean generateCode() {
        List<CodeVOExt> codeList = findCodeList();
        List<ModifyCode> modifyList = getModifiedCodeList(codeList);
        return doGenerate(modifyList);
    }

    private Boolean doGenerate(List<ModifyCode> modifyList) {
        List<String> addList = new ArrayList<>();
        List<String> updateList = new ArrayList<>();
        modifyList.forEach(modifyCode -> {
            switch (modifyCode.getModifyStatus()) {
                case ADD:
                    insertList(modifyCode);
                    addList.add(modifyCode.getTypeCode());
                    break;
                case UPDATE:
                    deleteThenInsertList(modifyCode);
                    updateList.add(modifyCode.getTypeCode());
                    break;
                default:
            }
        });

        /*String addStr = StringUtils.join(addList, "，");
        String updateStr = StringUtils.join(updateList, "，");*/
        /*return String.format("新增码表：[%s]，变更码表：[%s]", addStr, updateStr);*/
        return addList.size() > 0 && updateList.size() > 0;
    }

    @Override
    public Boolean generateCode(CodeVOExt params) throws MyBusinessException {
        CodeModifyStatusEnum modifyStatus = CodeModifyStatusEnum.getByCode(params.getModifyStatus());
        List<EnumVO> enumList = getEnumList(params.getTypeCode());
        EnumCodeInfo enumCodeInfo = getEnumCodeInfo(params.getTypeCode());
        ModifyCode modifyCode = new ModifyCode(modifyStatus, params.getTypeCode(), enumCodeInfo.typeName(), enumList, new Date());
        return doGenerate(Lists.newArrayList(modifyCode));
    }

    private List<ModifyCode> getModifiedCodeList(List<CodeVOExt> codeVOList) {
        List<ModifyCode> modifyList = new ArrayList<>();
        Map<String, List<CodeVO>> codeVOListMap = getCodeGroupMap(codeVOList);
        Set<Class<?>> enumClassList = getEnumClassList();
        for (Class<?> enumerate : enumClassList) {
            EnumCodeInfo enumCodeInfo = enumerate.getAnnotation(EnumCodeInfo.class);
            String typeCode = getTypeCode(enumerate, enumCodeInfo);
            String typeName = enumCodeInfo.typeName();

            List<CodeVO> codeList = codeVOListMap.get(typeCode);
            List<EnumVO> enumList = getEnumList(enumerate);
            Date createTs = new Date();

            if (codeList == null) {
                modifyList.add(new ModifyCode(CodeModifyStatusEnum.ADD, typeCode, typeName, enumList, createTs));
                continue;
            }

            createTs = Optional.ofNullable(codeList.get(0).getCreateTs()).orElse(createTs);

            if (codeList.size() != enumList.size()) {
                modifyList.add(new ModifyCode(CodeModifyStatusEnum.UPDATE, typeCode, typeName, enumList, createTs));
                continue;
            }

            for (int i = 0; i < codeList.size(); i++) {
                CodeVO codeVO = codeList.get(i);
                EnumVO enumVO = enumList.get(i);
                if (codeVO.getTypeName().equals(typeName)
                        && codeVO.getConfigCode().equals(enumVO.getCode()) && codeVO.getConfigName().equals(enumVO.getName())
                        && StringUtils.defaultIfBlank(codeVO.getRemark(),"").equals(StringUtils.defaultIfBlank(enumVO.getRemark(),""))) {
                    continue;
                }

                modifyList.add(new ModifyCode(CodeModifyStatusEnum.UPDATE, typeCode, typeName, enumList, createTs));
                break;
            }

            modifyList.add(new ModifyCode(CodeModifyStatusEnum.NORMAL, typeCode, typeName, enumList, createTs));
        }
        return modifyList;
    }

    private Map<String, List<CodeVO>> getCodeGroupMap(List<CodeVOExt> codeVOList) {
        return codeVOList.stream().collect(Collectors.groupingBy(CodeVO::getTypeCode));
    }

    private void deleteThenInsertList(ModifyCode modifyCode) {
        deleteByTypeCode(modifyCode.getTypeCode());
        insertList(modifyCode);
    }

    @Override
    public void deleteByTypeCode(String typeCode) {
        if (StringUtils.isEmpty(typeCode)) {
            throw new MyBusinessException("系统错误，typeCode不能为空！");
        }
        new LambdaUpdateChainWrapper<>(CodeEntity.class).eq(CodeEntity::getTypeCode, typeCode).remove();
    }

    @Override
    public void deleteById(String id) {
        new LambdaUpdateChainWrapper<>(CodeEntity.class).eq(CodeEntity::getId, id).remove();
    }

    @Override
    public ResponseResult updateByCondition(String typeCode, String configCode, String userId) {
        new LambdaUpdateChainWrapper<>(CodeEntity.class).eq(CodeEntity::getTypeCode, typeCode).set(CodeEntity::getConfigCode, configCode).update();
        return new ResponseResult("操作成功！");
    }

    @Override
    public CodeVO findExpRemindDays(Integer qualityDays) {
        Map<String, Object> params = new HashMap<>();
        params.put("qualityDays", qualityDays);
        return baseMapper.findExpRemindDays(params);
    }

    private void insertList(ModifyCode modifyCode) {
        List<CodeVO> list = IntStream.range(0, modifyCode.getEnumList().size()).mapToObj(idx -> {
            EnumVO item = modifyCode.getEnumList().get(idx);
            String configCode = item.getCode();
            String configName = item.getName();
            String remark = StringUtils.defaultIfBlank(item.getRemark(),"");
            short indexNo = (short) (idx + 1);

            CodeVO code = new CodeVO();
            code.setId(getCodeId(modifyCode.getTypeCode(), String.valueOf(indexNo)));
            code.setIndexNo(indexNo);
            code.setTypeCode(modifyCode.getTypeCode());
            code.setTypeName(modifyCode.getTypeName());
            code.setConfigCode(configCode);
            code.setConfigName(configName);
            code.setRemark(remark);

            return code;
        }).collect(Collectors.toList());

        baseMapper.insert(BeanCopy.createNewList(list, CodeEntity.class));
    }

    private String getCodeId(String typeCode, String indexNo) {
        return typeCode + "_" + indexNo;
    }

    public String getTypeCode(Class<?> enumerate, EnumCodeInfo enumCodeInfo) {
        String typeCode = null;

        if (enumCodeInfo != null) {
            typeCode = enumCodeInfo.typeCode();
        }

        if (StringUtils.isEmpty(typeCode)) {

            typeCode = CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, enumerate.getSimpleName().replace("Enum", "")).toUpperCase();
        }

        return typeCode;
    }

    @SuppressWarnings({"WeakerAccess", "unused"})
    private class ModifyCode {

        /**
         * 分类编码
         */
        private String typeCode;
        /**
         * 分类名称
         */
        private String typeName;
        /**
         *
         */
        private CodeModifyStatusEnum modifyStatus;

        private List<EnumVO> enumList;

        ModifyCode(CodeModifyStatusEnum modifyStatus) {
            this.modifyStatus = modifyStatus;
        }

        ModifyCode(CodeModifyStatusEnum modifyStatus, String typeCode, String typeName, List<EnumVO> enumList, Date createTs) {
            this.typeCode = typeCode;
            this.typeName = typeName;
            this.modifyStatus = modifyStatus;
            this.enumList = enumList;
            this.createTs = createTs;
        }

        /**
         * 创建时间
         */
        private Date createTs;

        public String getTypeCode() {
            return typeCode;
        }

        public void setTypeCode(String typeCode) {
            this.typeCode = typeCode;
        }

        public String getTypeName() {
            return typeName;
        }

        public void setTypeName(String typeName) {
            this.typeName = typeName;
        }

        public CodeModifyStatusEnum getModifyStatus() {
            return modifyStatus;
        }

        public void setModifyStatus(CodeModifyStatusEnum modifyStatus) {
            this.modifyStatus = modifyStatus;
        }

        public List<EnumVO> getEnumList() {
            return enumList;
        }

        public void setEnumList(List<EnumVO> enumList) {
            this.enumList = enumList;
        }

        public Date getCreateTs() {
            return createTs;
        }

        public void setCreateTs(Date createTs) {
            this.createTs = createTs;
        }


    }

}
