package com.yzpc.library.mapper;

import com.yzpc.library.entity.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper {
    List<User> queryUserlist(User user);

    @Select("select * from user where user_id=#{userId}")
    User queryUserById(int userId);

    @Select("select * from user where user_name=#{userName}")
    User queryUserByName(String userName);

    void addUser(User user);

    void updateUser(User user);

    @Delete("delete from user where user_id=#{userId}")
    void deleteById(int userId);
}
