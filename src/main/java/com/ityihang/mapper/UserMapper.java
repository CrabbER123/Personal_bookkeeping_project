package com.ityihang.mapper;


import com.ityihang.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {


    //注册
    @Insert("insert into user (username, password_hash, email, create_time) VALUES " +
            "(#{username},#{passwordHash},#{email},#{createTime})")
    @Options(useGeneratedKeys = true,keyProperty = "id")
    void add(User user);

    //根据用户名查找
    @Select("select * from user where username = #{username}")
    User findByUsername(String username);

    //根据id查找
    @Select("select * from user where id = #{id}")
    User findById(Integer id);


}