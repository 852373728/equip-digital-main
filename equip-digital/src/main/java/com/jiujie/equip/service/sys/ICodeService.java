package com.jiujie.equip.service.sys;


import com.baomidou.mybatisplus.extension.service.IService;
import com.jiujie.equip.entity.CodeEntity;
import com.jiujie.equip.exception.MyBusinessException;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.util.ResponseResult;
import com.jiujie.equip.vo.sys.CodeVO;
import com.jiujie.equip.vo.sys.CodeVOExt;
import com.jiujie.equip.vo.sys.EnumVO;

import java.util.List;
import java.util.Set;

/**
 * 码表 接口
 *
 * @author cjq
 * created on  2020/08/18
 */
public interface ICodeService extends IService<CodeEntity> {

    /**
     * 页面列表
     *
     * @param page 页面
     * @return 列表
     * @throws MyBusinessException 业务异常
     */
    PageCondition<CodeVOExt, CodeVOExt> getCodePage(PageCondition<CodeVOExt, CodeVOExt> page) throws MyBusinessException;

    /**
     * 枚举 页面列表
     *
     * @param page 页面
     * @return 列表
     * @throws MyBusinessException 业务异常
     */
    PageCondition<EnumVO, CodeVOExt> getEnumPage(PageCondition<EnumVO, CodeVOExt> page) throws MyBusinessException;

    /**
     * 码表组 页面列表
     *
     * @param page 页面
     * @return 列表
     * @throws MyBusinessException 业务异常
     */
    PageCondition<CodeVOExt, CodeVOExt> getCodeGroupPage(PageCondition<CodeVOExt, CodeVOExt> page) throws MyBusinessException;

    /**
     * 列表查询
     *
     * @return 列表
     * @throws MyBusinessException 业务异常
     */
    List<CodeVOExt> findCodeList() throws MyBusinessException;

    /**
     * 列表查询 根据分类代码
     *
     * @param typeCode 分类代码
     * @return 列表
     * @throws MyBusinessException 业务异常
     */
    List<CodeVOExt> findByTypeCode(String typeCode) throws MyBusinessException;

    /**
     * 根据条件获取一条记录
     *
     * @param typeCode   分类代码
     * @param configName 码表名称
     * @return 实体
     * @throws MyBusinessException 业务异常
     */
    CodeVO getCodeByParams(String typeCode, String configName);

    /**
     * 根据条件获取码表编码
     *
     * @param typeCode   分类代码
     * @param configName 码表名称
     * @return 码表编码
     */
    String getConfigCodeByParams(String typeCode, String configName);

    /**
     * 根据条件获取码表名称
     *
     * @param typeCode   分类代码
     * @param configCode 码表编码
     * @return 码表名称
     */
    String getConfigNameByParams(String typeCode, String configCode);

    /**
     * 保存列表
     *
     * @param list          列表
     * @param currentUserId 用户
     */
    void saveCodeList(List<CodeVOExt> list, String currentUserId);

    /**
     * 根据码表分类编码 获取枚举类
     *
     * @param typeCode 码表分类
     * @return 枚举类
     */
    Class<?> getEnumClass(String typeCode);

    /**
     * 获取枚举类列表
     *
     * @return 枚举类
     */
    Set<Class<?>> getEnumClassList();

    /**
     * 获取枚举包列表
     *
     * @return 枚举包
     */
    List<String> getEnumPackageList();

    /**
     * 枚举列表
     *
     * @param typeCode 码表分类
     * @return 列表
     */
    List<EnumVO> getEnumList(String typeCode);

    /**
     * 枚举列表
     *
     * @param enumerate 枚举
     * @return 列表
     */
    List<EnumVO> getEnumList(Class<?> enumerate);

    /**
     * 生成码表
     *
     * @return 消息
     * @throws MyBusinessException 异常
     */
    Boolean generateCode() throws MyBusinessException;

    /**
     * 生成码表
     *
     * @return 消息
     * @throws MyBusinessException 异常
     */
    Boolean generateCode(CodeVOExt params) throws MyBusinessException;

    /**
     * 根据分类编码删除
     *
     * @param typeCode 分类编码
     * @throws MyBusinessException 业务异常
     */
    void deleteByTypeCode(String typeCode) throws MyBusinessException;

    /**
     * 根据ID删除
     *
     * @param id 主键
     */
    void deleteById(String id);

    ResponseResult updateByCondition(String typeCode, String configCode, String userId);

    CodeVO findExpRemindDays(Integer qualityDays);
}
