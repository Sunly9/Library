package com.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 图书管理系统启动类（核心入口）
 */
@SpringBootApplication // 自动扫描com.library下的所有组件（controller/service/repository）
public class LibraryApplication {
    // 项目启动入口方法
    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
    }
}
