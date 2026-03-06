package com.jd.controller.user;

import com.jd.Result.PageResult;
import com.jd.Result.Result;
import com.jd.pojo.dto.UserPageQueryDTO;
import com.jd.pojo.entity.User;
import com.jd.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/save")
    public Result<String> save(@RequestBody User user) {
        userService.save(user);
        return Result.success();
    }

    @GetMapping("/page")
    public Result<PageResult> page(UserPageQueryDTO userPageQueryDTO) {
        log.info("用户分页查询，参数为: {}",  userPageQueryDTO);
        PageResult pageResult = userService.pageQuery(userPageQueryDTO);
        return Result.success(pageResult);

    }
}
