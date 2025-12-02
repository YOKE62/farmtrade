package com.yzpc.library.controller;

import com.yzpc.library.dto.UserLoginDto;
import com.yzpc.library.entity.User;
import com.yzpc.library.service.UserService;
import com.yzpc.library.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {
    @Autowired
    private UserService userService;
    @PostMapping("/login")
    public R login(@RequestBody UserLoginDto user){//requstbody解析前端传递过来的对象，自动调用set函数对应

        boolean exist=userService.checkExist(user);
        if(exist)
            return R.success();
        else
            return R.error();
    }

}
//package com.yzpc.library.controller;
//
//import com.yzpc.library.dto.UserLoginDto;
//import com.yzpc.library.service.UserService;
//import com.yzpc.library.utils.R;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class LoginController {
//
//    @Autowired
//    private UserService userService;
//
//    @PostMapping("/login")
//    public R login(@RequestBody UserLoginDto user) {
//        try {
//            System.out.println("登录请求: " + user.getUserName());
//
//            boolean exist = userService.checkExist(user);
//            if (exist) {
//                System.out.println("登录成功");
//                return R.success("登录成功");
//            } else {
//                System.out.println("登录失败：用户名或密码错误");
//                return R.loginError(); // 使用特定的登录错误码
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            return R.error("系统异常: " + e.getMessage());
//        }
//    }
//}