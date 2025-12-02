package com.yzpc.library.entity;

import lombok.Data;

//用户信息实体类
@Data
public class User {
    private Integer userId;
    private String userName;
    private String userPassword;
    private String userEmail;
    private String userRole;
    private String userStatus;

}
