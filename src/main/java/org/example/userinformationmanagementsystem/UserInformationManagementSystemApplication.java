package org.example.userinformationmanagementsystem;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;

// 应用程序主类
@SpringBootApplication// 启动 Spring Boot 应用程序
@MapperScan("org.example.userinformationmanagementsystem.mapper")// 扫描 MyBatis 映射接口
public class UserInformationManagementSystemApplication {

    // 应用程序入口方法，用于启动 Spring Boot 应用程序
    public static void main(String[] args) {
        // 启动 Spring Boot 应用程序
        SpringApplication.run(UserInformationManagementSystemApplication.class, args);
    }
    @GetMapping("/test")
    public String test() {
        return "Controller works!";
    }
}

