package org.example.userinformationmanagementsystem.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.example.userinformationmanagementsystem.entity.MyUser;
import org.example.userinformationmanagementsystem.mapper.MyUserMapper;
import org.example.userinformationmanagementsystem.service.MyUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// 用户服务实现类
@Service// 标记为 Spring 服务组件，自动注入依赖
public class MyUserServiceImpl implements MyUserService {

    // 用户映射接口，用于数据库操作
    @Autowired// 自动注入 MyUserMapper 实例
    private MyUserMapper myUserMapper;

    // 保存用户方法
    @Override// 实现 MyUserService 接口的 saveUser 方法
    public boolean saveUser(MyUser user) {
        // 调用 MyUserMapper 实例的 insert 方法保存用户
        // 如果返回值大于 0，说明保存成功
        // 否则，说明保存失败
        return myUserMapper.insert(user) > 0;
    }

    // 查询所有用户方法
    @Override// 实现 MyUserService 接口的 findAll 方法
    public List<MyUser> findAll() {
        // 调用 MyUserMapper 实例的 selectList 方法查询所有用户
        // return myUserMapper.selectList(null);
        return myUserMapper.selectList(null);
    }

    // 查询用户方法，根据用户名查询
    @Override// 实现 MyUserService 接口的 findByUname 方法
    public List<MyUser> findByUname(String uname) {
        // 调用 MyUserMapper 实例的 selectList 方法根据用户名查询用户
        LambdaQueryWrapper<MyUser> wrapper = new LambdaQueryWrapper<>();
        // 添加查询条件，根据用户名查询
        // 如果用户名存在，返回用户列表
        // 如果用户名不存在，返回空列表
        wrapper.eq(MyUser::getUname, uname);
        // 返回查询结果
        return myUserMapper.selectList(wrapper);
    }

    // 查询用户方法，根据用户查询ID查询
    @Override// 实现 MyUserService 接口的 findById 方法
    public MyUser findById(Integer id) {
        // 调用 MyUserMapper 实例的 selectById 方法根据用户查询ID查询用户
        // 如果用户存在，返回用户对象
        // 如果用户不存在，返回 null
        // return myUserMapper.selectById(id);
        return myUserMapper.selectById(id);
    }
}
