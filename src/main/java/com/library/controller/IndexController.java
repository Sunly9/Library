package com.library.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 首页控制器
 */
@Controller
public class IndexController {

    /**
     * 系统首页
     */
    @GetMapping("/")
    public String index() {
        return "index";  // 对应templates/index.html
    }
}