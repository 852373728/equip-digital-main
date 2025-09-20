/* eslint-disable */
/*
* 后端服务生成，不可修改
* */
const Enum = {
    
    /*
    * 码表枚举匹配状态
    * */
    codeModifyStatus: {
        /* 枚举新增 - success */
        ADD: '1',
        /* 枚举修改 - warning */
        UPDATE: '2',
        /* 已同步数据 - green */
        GENERATED: '3',
        /* 枚举未改动 - black */
        NORMAL: '4',
        /* 仅存在码表 - gray */
        ENUM_NOT_EXISTS: '5',
    },

    /*
    * 启用状态
    * */
    isActive: {
        /* 启用 */
        _1: '1',
        /* 禁用 */
        _0: '0',
    },

    /*
    * 菜单类型
    * */
    menuType: {
        /* 网站 */
        _1: '1',
        /* 手机h5 */
        _2: '2',
    },

    /*
    * 角色类型
    * */
    roleType: {
        /* 超级管理员 */
        _01: '01',
        /* 普通管理员 */
        _02: '02',
        /* 普通用户 */
        _09: '09',
    },

    /*
    * 是否
    * */
    yesNo: {
        /* 是 */
        _1: '1',
        /* 否 */
        _0: '0',
    },

};

export default Enum;