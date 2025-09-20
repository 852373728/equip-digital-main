package com.jiujie.equip.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jiujie.equip.entity.UserEntity;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.vo.sys.UserVO;

import java.util.List;
import java.util.Map;

public interface UserMapper extends BaseMapper<UserVO> {
    UserVO getLoginUser(Map<String, Object> params);

    UserVO getUserById(Map<String, Object> params);

    List<UserVO> getUserByRoleLevelAndRole(Map<String, Object> params);

    List<UserVO> checkUserName(Map<String, Object> params);

    List<UserVO> checkJobNo(Map<String, Object> params);

    List<UserVO> checkPhone(Map<String, Object> params);

    PageCondition<UserVO, UserVO> findUserList(PageCondition<UserVO, UserVO> page);
}
