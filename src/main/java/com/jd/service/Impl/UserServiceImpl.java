package com.jd.service.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.jd.Result.PageResult;
import com.jd.mapper.UserMapper;
import com.jd.pojo.dto.UserPageQueryDTO;
import com.jd.pojo.entity.User;
import com.jd.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public void save(User user) {
        userMapper.save(user);
    }

    @Override
    public PageResult pageQuery(UserPageQueryDTO userPageQueryDTO) {
        log.info("分页查询页面参数：page = {}, pageSize = {}", userPageQueryDTO.getPage(), userPageQueryDTO.getPageSize());
        PageHelper.startPage(userPageQueryDTO.getPage(), userPageQueryDTO.getPageSize());
        Page<User> userList = (Page<User>) userMapper.pageQuery();
        return new PageResult(userList.getTotal(), userList.getResult());
    }



}
