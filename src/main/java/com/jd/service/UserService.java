package com.jd.service;

import com.jd.Result.PageResult;
import com.jd.pojo.dto.UserPageQueryDTO;
import com.jd.pojo.entity.User;


public interface UserService {

    /**
     * 新增
     * @param user
     */
    void save(User user);

    /**
     * 分页查询全部用户
     */
    PageResult pageQuery(UserPageQueryDTO userPageQueryDTO);

}
