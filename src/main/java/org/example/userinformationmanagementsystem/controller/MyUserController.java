package org.example.userinformationmanagementsystem.controller;

// Controller 层 (提供 /save, /findAll, /findByUname, /getOne 接口)

import org.example.userinformationmanagementsystem.entity.MyUser;
import org.example.userinformationmanagementsystem.service.MyUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 用户控制器
// 提供用户相关的 API 接口，如添加用户、查询所有用户、根据用户名查询用户、根据ID查询用户等

@RestController
@RequestMapping("/user")// 定义请求映射路径，/user 开头的请求都由 MyUserController 处理
public class MyUserController {

    // 注入 MyUserService 服务，用于调用业务逻辑
    @Autowired// 自动注入 MyUserService 实例
    private MyUserService myUserService;// 用户服务实例

    // 添加测试数据 (POST 方式，接收 JSON)
    @PostMapping("/save")// 定义请求映射路径，/user/save
    public Map<String, Object> saveUser(@RequestBody MyUser user) {
        // 调用 MyUserService 保存用户
        boolean result = myUserService.saveUser(user);
        // 返回添加结果
        Map<String, Object> response = new HashMap<>();// 响应映射，包含添加结果和消息
        response.put("success", result);// 添加成功
        response.put("message", result ? "添加成功" : "添加失败");// 添加成功或失败消息
        return response;
    }

    // 查询所有用户
    @GetMapping("/findAll")// 定义请求映射路径，/user/findAll
    public List<MyUser> findAll() {
        // 调用 MyUserService 查询所有用户
        return myUserService.findAll();
    }

    // 根据用户名查询 (GET 请求，参数 uname)
    @GetMapping("/findByUname")// 定义请求映射路径，/user/findByUname
    public List<MyUser> findByUname(@RequestParam String uname) {
        // 调用 MyUserService 根据用户名查询用户
        return myUserService.findByUname(uname);
    }

    // 根据ID查询用户
    @GetMapping("/getOne")// 定义请求映射路径，/user/getOne
    public MyUser getOne(@RequestParam Integer id) {
        // 调用 MyUserService 根据ID查询用户
        return myUserService.findById(id);
    }
}
