package org.example.userinformationmanagementsystem.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.userinformationmanagementsystem.entity.MyUser;
// 用户映射接口
// 继承 BaseMapper，提供基本的 CRUD 操作
// 无需手动编写方法，BaseMapper 已提供 insert, selectById, selectList, selectOne 等
@Mapper
public interface MyUserMapper extends BaseMapper<MyUser> {
    // 无需手动编写方法，BaseMapper 已提供 insert, selectById, selectList, selectOne 等
    // 若需要按用户名查询，可使用 QueryWrapper 或在 XML 中自定义（演示用）
}
