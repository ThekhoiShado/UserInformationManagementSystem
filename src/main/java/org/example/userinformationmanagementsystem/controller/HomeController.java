package org.example.userinformationmanagementsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller //Controller 标识为控制器，处理 HTTP 请求
public class HomeController {

    @GetMapping("/")
    @ResponseBody // 标识为 RESTful 控制器，返回 JSON 格式的响应
    public String home() {
        return "欢迎使用用户信息管理系统！";
    }
}