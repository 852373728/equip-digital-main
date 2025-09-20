package com.jiujie.equip.enumerate;

import com.jiujie.equip.annotation.EnumCodeInfo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author Auto Generate
 * created on  FastDateFormat[yyyy-MM-dd,zh_CN,Asia/Shanghai]
 */
@EnumCodeInfo(typeCode = "IS_ACTIVE", typeName = "启用状态")
public enum IsActiveEnum {

    _1("1", "启用"),
    _0("0", "禁用"),
    ;

    private String name;

    private String code;


    IsActiveEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }


    private static List<Map<String, Object>> list = new ArrayList<>();

    private static Map<String, Object> map = new HashMap<>();

    /**
     * 转换成List<Map>
     * JSON类似：[{code:1,name:"名称1"},{code:2,name:"名称2"},{code:3,name:"名称3"}...]
     */
    public static List<Map<String, Object>> toList() {
        if (list.isEmpty()) {
            for (IsActiveEnum enumerate : IsActiveEnum.values()) {
                Map<String, Object> map = new HashMap<>();
                map.put("name", enumerate.getName());
                map.put("code", enumerate.getCode());
                //
                list.add(map);
            }
        }
        return list;
    }

    /**
     * 转换成Map
     * JSON类似：{"1":"名称1","2":"名称2","3":"名称3"}
     */
    public static Map<String, Object> toMap() {
        if (map.isEmpty()) {
            for (IsActiveEnum enumerate : IsActiveEnum.values()) {
                map.put(enumerate.getCode(), enumerate.getName());
            }
        }
        return map;
    }

    public static IsActiveEnum getByCode(String code) {
        IsActiveEnum _enum = null;
        for (IsActiveEnum enumerate : IsActiveEnum.values()) {
            if (enumerate.getCode().equals(code)) {
                _enum = enumerate;
                break;
            }
        }
        return _enum;
    }
}