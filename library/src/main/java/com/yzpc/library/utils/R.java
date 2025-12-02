package com.yzpc.library.utils;

import java.util.HashMap;

public class R extends HashMap<String, Object> {
    /** 状态码 */
    public static final String CODE_TAG = "code";

    /** 返回内容 */
    public static final String MSG_TAG = "msg";

    /** 数据对象 */
    public static final String DATA_TAG = "data";

    public R() {
    }

    public R(int code, String msg) {
        super.put(CODE_TAG, code);
        super.put(MSG_TAG, msg);
    }

    public R(int code, String msg, Object data) {
        super.put(CODE_TAG, code);
        super.put(MSG_TAG, msg);
        if (data != null) {
            super.put(DATA_TAG, data);
        }
    }

    // 成功方法
    public static R success() {
        return new R(200, "操作成功");
    }

    public static R success(String msg) {
        return new R(200, msg);
    }

    public static R success(String msg, Object data) {
        return new R(200, msg, data);
    }

    // 错误方法 - 修正状态码
    public static R error() {
        return new R(500, "操作失败");
    }

    public static R error(String msg) {
        return new R(500, msg);
    }

    public static R error(String msg, Object data) {
        return new R(500, msg, data);
    }

    // 登录特定的错误码
    public static R loginError() {
        return new R(401, "用户名或密码错误");
    }
}