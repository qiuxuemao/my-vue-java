package com.jd.mapper;

import com.jd.pojo.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper {

    /**
     * 插入用户信息
     * @param user
     */
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into user (username, email, role) values (#{username}, #{email}, #{role})")
    void save(User user);

    /**
     * 分页查询全部用户
     * @return
     */
    @Select("select * from user order by create_time desc")
    List<User> pageQuery();
}
