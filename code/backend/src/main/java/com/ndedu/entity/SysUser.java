//Entity（实体类） = 仓库里的原始货物。它和数据库表一一对应，长什么样取决于数据库的设计（包含了密码、删除标记等）。
package com.ndedu.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("sys_user") // 与数据库中的表对应
public class SysUser implements Serializable {
//由于 serialVersionUID 的存在，这个对象可以被写入磁盘文件，或者通过网络（如 Redis 缓存、RPC 调用）进行传输，否则会抛出 NotSerializableException 异常。
    private static final long serialVersionUID = 1L;
//    标识 id 为主键，并且采用数据库自增策略
    @TableId(type = IdType.AUTO)
    private  Long id;

    private  String username;
    private  String password;
    private  String nickname;//昵称
    private  String email;
    private  String phone;
    private  String avatar;//头像
    private Integer gender;
    private Integer status;

    @TableLogic //逻辑删除注解
    @TableField(fill = FieldFill.INSERT)
    private Integer deleted;
//自动更新或插入指定的默认数据
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField(exist = false)
    private java.util.List<String> roles;
    @TableField(exist = false)
    private java.util.List<SysMenu> menus;
}
