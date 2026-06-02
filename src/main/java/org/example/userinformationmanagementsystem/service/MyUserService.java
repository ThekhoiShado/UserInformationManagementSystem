package org.example.userinformationmanagementsystem.service;

import org.example.userinformationmanagementsystem.entity.MyUser;

import java.util.List;

// 用户服务接口
public interface MyUserService {
    // 定义服务方法，如添加用户、查询所有用户、根据用户名查询用户、根据ID查询用户等
    // 添加用户
    boolean saveUser(MyUser user);
    // 查询所有用户
    List<MyUser> findAll();
    // 根据用户名查询用户
    List<MyUser> findByUname(String uname);
    // 根据ID查询用户
    MyUser findById(Integer id);
}
