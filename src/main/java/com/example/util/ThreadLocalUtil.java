package com.example.util;

import com.example.pojo.LoginInfo;

public class ThreadLocalUtil {
    private static final ThreadLocal<LoginInfo> tl = new ThreadLocal<>();

    public static void set(LoginInfo loginInfo) {
        tl.set(loginInfo);
    }

    public static LoginInfo get() {
        return tl.get();
    }

    public static void remove() {
        tl.remove();
    }
}
