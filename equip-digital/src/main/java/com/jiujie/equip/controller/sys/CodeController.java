package com.jiujie.equip.controller.sys;

import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.github.xiaoymin.knife4j.annotations.ApiSort;
import com.google.common.collect.Maps;
import com.jiujie.equip.controller.BaseController;
import com.jiujie.equip.controller.sys.handler.CodeHandler;
import com.jiujie.equip.service.sys.ICodeService;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.util.RedisKey;
import com.jiujie.equip.util.ResponseResult;
import com.jiujie.equip.vo.sys.CodeVO;
import com.jiujie.equip.vo.sys.CodeVOExt;
import com.jiujie.equip.vo.sys.EnumVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 码表
 *
 * @author cjq
 * created on  2020/08/18
 */
@Controller
@RequestMapping("/sys/code")
@Tag(name = "码表")
@ApiSort(60)
public class CodeController extends BaseController {

    final String CODE_LIST_CACHE_KEY = RedisKey.CODE_LIST_CACHE+"base_code_cache";

    @Resource
    private ICodeService codeService;
    @Resource
    private RedisTemplate<String,Map> redisTemplate;
    @Resource
    private CodeHandler codeHandler;

    /**
     * 获取码表列表
     *
     * @param typeCode 码表分类代码
     * @return 码表列表
     */
    @GetMapping("/list.json")
    @ResponseBody
    @Operation(summary = "码表列表")
    @ApiOperationSupport(order = 1)
    public List<CodeVO> findCodeList(String typeCode) {
        return getCodeGroupMapFromCache().get(typeCode);
    }

    /**
     * 码表
     *
     * @param typeCode 码表分类代码
     * @return 码表
     */
    @GetMapping("/map.json")
    @ResponseBody
    @Operation(summary = "码表映射")
    @ApiOperationSupport(order = 2)
    public Map<String, Object> codeMap(String typeCode) {
        List<CodeVO> codeVOList = getCodeGroupMapFromCache().get(typeCode);
        Map<String, Object> map = Maps.newHashMap();
        for (CodeVO codeVO : codeVOList) {
            map.put(codeVO.getConfigCode(), codeVO.getConfigName());
        }
        return map;
    }

    /**
     * 码表缓存
     *
     * @return 码表
     */
    @GetMapping("/getCodeGroupMapFromCache.json")
    @ResponseBody
    @Operation(summary = "码表缓存")
    @ApiOperationSupport(order = 3)
    public Map<String, List<CodeVO>> getCodeGroupMapFromCache() {
        Map<String, List<CodeVO>> codeGroupMap = redisTemplate.opsForValue().get(CODE_LIST_CACHE_KEY);
        if (codeGroupMap == null) {
            codeGroupMap = codeService.findCodeList().stream().collect(Collectors.groupingBy(CodeVO::getTypeCode));
            redisTemplate.opsForValue().set(CODE_LIST_CACHE_KEY,codeGroupMap);
        }
        return codeGroupMap;
    }

    @GetMapping("/reloadCodeCache.json")
    @ResponseBody
     @Operation(summary = "更新缓存")
    @ApiOperationSupport(order = 4)
    public ResponseResult reloadCodeCache() {
        redisTemplate.delete(CODE_LIST_CACHE_KEY);
        getCodeGroupMapFromCache();
        return new ResponseResult("更新缓存成功！");
    }

    /**
     * 列表
     *
     * @param page 页面参数
     * @return 页面信息
     */
    @PostMapping("/getCodePage.json")
    @ResponseBody
     @Operation(summary = "码表分页")
    @ApiOperationSupport(order = 5)
    public PageCondition<CodeVOExt, CodeVOExt> getCodePage(@RequestBody PageCondition<CodeVOExt, CodeVOExt> page) {
        return codeService.getCodePage(page);
    }

    /**
     * 保存
     *
     * @param list 实体
     * @return 响应结果
     */
    @PostMapping("/saveCodeList.json")
    @ResponseBody
     @Operation(summary = "保存列表")
    @ApiOperationSupport(order = 6)
    public ResponseResult saveCodeList(@RequestBody List<CodeVOExt> list) {
        codeService.saveCodeList(list, getCurrentUserId());
        reloadCodeCache();
        return new ResponseResult("保存成功");
    }

    /**
     * 枚举分页
     *
     * @param page 页面参数
     * @return 页面信息
     */
    @PostMapping("/getEnumPage.json")
    @ResponseBody
    @Operation(summary = "枚举分页")
    @ApiOperationSupport(order = 7)
    public PageCondition<EnumVO, CodeVOExt> getEnumPage(@RequestBody PageCondition<EnumVO, CodeVOExt> page) {
        return codeService.getEnumPage(page);
    }

    /**
     * 枚举列表
     *
     * @param typeCode 码表编码
     * @return 页面信息
     */
    @GetMapping("/findEnumList.json")
    @ResponseBody
     @Operation(summary = "枚举列表")
    @ApiOperationSupport(order = 8)
    public List<EnumVO> findEnumList(String typeCode) {
        return codeService.getEnumList(typeCode);
    }

    /**
     * 枚举包列表
     *
     * @return 页面信息
     */
    @GetMapping("/findEnumPackageList.json")
    @ResponseBody
     @Operation(summary = "枚举包列表")
    @ApiOperationSupport(order = 9)
    public List<String> findEnumPackageList() {
        return codeService.getEnumPackageList();
    }

    /**
     * 码表组 页面
     *
     * @param page 页面参数
     * @return 页面信息
     */
    @PostMapping("/getCodeGroupPage.json")
    @ResponseBody
     @Operation(summary = "码表组分页")
    @ApiOperationSupport(order = 10)
    public PageCondition<CodeVOExt, CodeVOExt> getCodeGroupPage(@RequestBody PageCondition<CodeVOExt, CodeVOExt> page) {
        PageCondition<CodeVOExt, CodeVOExt> pageInfo = codeService.getCodeGroupPage(page);

        return pageInfo;
    }

    /**
     * 生成码表并刷新缓存
     */
    public void generateCodeThenReloadCache() {
        codeService.generateCode();
        reloadCodeCache();
    }

    @GetMapping("/generateCode.json")
    @ResponseBody
     @Operation(summary = "生成码表(根据参数)")
    @ApiOperationSupport(order = 12)
    public ResponseResult generateCode(Boolean isDev) {
        generateCodeThenReloadCache();
        return new ResponseResult("生成码表成功！", isDev ? codeHandler.getCodeJsObject() : null);
    }


    /**
     * 根据分类代码删除
     *
     * @param typeCode 分类编码
     * @return 响应结果
     */
    @PostMapping("/deleteByTypeCode.json")
    @ResponseBody
     @Operation(summary = "删除码表(根据typeCode)")
    @ApiOperationSupport(order = 13)
    public ResponseResult deleteByTypeCode(String typeCode) {
        codeService.deleteByTypeCode(typeCode);
        reloadCodeCache();
        return new ResponseResult("删除成功");
    }

    /**
     * 根据id删除
     *
     * @param id 主键
     * @return 响应结果
     */
    @PostMapping("/deleteById.json")
    @ResponseBody
     @Operation(summary = "删除码表(根据id)")
    @ApiOperationSupport(order = 14)
    public ResponseResult deleteById(String id) {
        codeService.deleteById(id);
        reloadCodeCache();
        return new ResponseResult("删除成功");
    }

    /**
     * 获取枚举包名
     *
     * @param typeCode 分类编码
     * @return 响应结果
     */
    @GetMapping("/getEnumPackageName.json")
    @ResponseBody
     @Operation(summary = "获取枚举包名")
    @ApiOperationSupport(order = 15)
    public ResponseResult getEnumPackageName(String typeCode) {
        return new ResponseResult(null, "获取枚举包名成功", codeHandler.getEnumPackagePath(typeCode));
    }

    /**
     * 生成枚举
     *
     * @param vo 实体
     * @return 响应结果
     */
    @PostMapping("/generateEnum.json")
    @ResponseBody
    @Operation(summary = "生成枚举")
    @ApiOperationSupport(order = 16)
    public ResponseResult generateEnumClass(@RequestBody CodeVOExt vo) {
        codeHandler.generateEnumClass(vo);
        codeHandler.generateEnumJs();
        return new ResponseResult("生成枚举成功!");
    }
}
