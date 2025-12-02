package com.yzpc.library.controller;

import com.yzpc.library.entity.User;
import com.yzpc.library.service.UserService;
import com.yzpc.library.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@Controller
@RestController  //等于responsebody（s数据以json形式返回）+requestmapping（标明接口）两个注解的作用
@RequestMapping("/user")

public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/list")

    public R queryUserList(User user){
        List<User> list=userService.queryUserlist(user);
        return R.success(null,list);
    }
    @PostMapping("/add")
    public R addUser(@RequestBody User user){
        try {
            userService.addUser(user);
            return R.success("用户添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return R.error("用户添加失败: " + e.getMessage());
        }
    }
    @PutMapping("/update")
    public R updateUser(@RequestBody User user){
        try {
            userService.updateUser(user);
            return R.success("用户更新成功");
        } catch (Exception e) {
            e.printStackTrace();
            return R.error("用户更新失败: " + e.getMessage());
        }
    }

    @DeleteMapping("/delete/{userId}")
    public R deleteUser(@PathVariable Integer userId){
        try {
            userService.deleteById(userId);
            return R.success("用户删除成功");
        } catch (Exception e) {
            return R.error("用户删除失败: " + e.getMessage());
        }
    }
}
