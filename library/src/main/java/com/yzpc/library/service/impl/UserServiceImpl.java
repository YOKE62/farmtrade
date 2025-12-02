package com.yzpc.library.service.impl;

import com.yzpc.library.dto.UserLoginDto;
import com.yzpc.library.entity.User;
import com.yzpc.library.mapper.UserMapper;
import com.yzpc.library.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.w3c.dom.events.UIEvent;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;
    @Override
    public List<User> queryUserlist(User user) {
        return userMapper.queryUserlist(user);
    }
    @Override
    public boolean checkExist(UserLoginDto user) {
        if (user == null || user.getUserName() == null) {
            return false;
        }

        User dbUser = userMapper.queryUserByName(user.getUserName());
        // 正确判断：检查数据库用户是否存在且密码匹配
        if (dbUser != null) {
            return dbUser.getUserPassword().equals(user.getUserPassword());
        }
        return false;
    }
    @Override
    public void addUser(User user) {
        try {
            System.out.println("添加用户: " + user);
            userMapper.addUser(user);
            System.out.println("用户添加成功，用户ID: " + user.getUserId());
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("添加用户失败", e);
        }
    }

    @Override
    public void updateUser(User user) {
        try {
            System.out.println("准备更新用户: " + user);

            // 检查必要字段
            if (user.getUserId() == null) {
                throw new RuntimeException("用户ID不能为空");
            }

            // 先查询用户是否存在
            User existingUser = userMapper.queryUserById(user.getUserId());
            if (existingUser == null) {
                throw new RuntimeException("用户不存在，ID: " + user.getUserId());
            }

            userMapper.updateUser(user);
            System.out.println("用户更新成功，用户ID: " + user.getUserId());

        } catch (Exception e) {
            System.err.println("更新用户失败: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("更新用户失败: " + e.getMessage(), e);
        }
    }
    @Override
    public void deleteById(int userId) {
        try {
            System.out.println("准备删除用户，用户ID: " + userId);

            // 检查用户是否存在
            User existingUser = userMapper.queryUserById(userId);
            if (existingUser == null) {
                throw new RuntimeException("用户不存在，ID: " + userId);
            }

            System.out.println("要删除的用户信息: " + existingUser);

            // 执行删除
            userMapper.deleteById(userId);
            System.out.println("用户删除成功，用户ID: " + userId);

        } catch (Exception e) {
            System.err.println("删除用户失败: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("删除用户失败: " + e.getMessage(), e);
        }
    }

}
//@Service
//public class UserServiceImpl implements UserService {
//
//    @Autowired
//    private UserMapper userMapper;
//
//    @Override
//    public List<User> queryUserlist(User user) {
//        return userMapper.queryUserlist(user);
//    }
//
//    @Override
//    public boolean checkExist(UserLoginDto user) {
//        if (user == null || user.getUserName() == null || user.getUserPassword() == null) {
//            System.out.println("用户参数为空");
//            return false;
//        }
//
//        System.out.println("开始查询用户: " + user.getUserName());
//        User dbUser = userMapper.queryUserByName(user.getUserName());
//        System.out.println("查询结果: " + dbUser);
//
//        if (dbUser != null) {
//            System.out.println("输入密码: " + user.getUserPassword());
//            System.out.println("数据库密码: " + dbUser.getUserPassword());
//            boolean match = dbUser.getUserPassword().equals(user.getUserPassword());
//            System.out.println("密码匹配: " + match);
//            return match;
//        }
//
//        System.out.println("用户不存在");
//        return false;
//    }
//}
