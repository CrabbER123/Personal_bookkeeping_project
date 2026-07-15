package com.ityihang.mapper;

import com.ityihang.dto.RegisterRequest;
import com.ityihang.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {


    @Insert("insert into user (username, password_hash, email, create_time) VALUES " +
            "(#{username},#{passwordHash},#{email},#{createTime})")
    void add(User user);

    @Select("select * from user where username = #{username}")
    User findByUsername(String username);

    @Select("select * from user where id = #{id}")
    User findById(Integer id);
}