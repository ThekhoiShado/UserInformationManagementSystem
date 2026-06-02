package org.example.userinformationmanagementsystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

// 用户实体类
// 定义用户的基本信息，如ID、用户名、性别、年龄等
@Data// 自动生成getter和setter方法
// 定义数据库表名，与数据库中的表名保持一致
@TableName("my_user")
public class MyUser {
    // 定义数据库主键，自增
    @TableId(type = IdType.AUTO)
    private Integer id;// 用户ID
    private String uname;// 用户名
    private String usex;// 用户性别
    private Integer age;// 用户年龄
}
