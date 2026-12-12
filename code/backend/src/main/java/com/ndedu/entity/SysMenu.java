package com.ndedu.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
@Data
public class SysMenu implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;

    private Long parentId;

    private String menuName;

    private String path;

    private String component;//前端组件路径。告诉 Vue/React 应该去加载哪个页面文件（如 system/user/index）

    private String icon;

    private Integer sort;//排序号。数字越小越靠前，用于决定菜单的上下顺序

    private String menuType;//菜单类型。通常 M代表目录（只有层级）、C代表菜单（可点击跳转页面）、F代表按钮（用于页面内权限控制，不显示在左侧栏）。

    private String permission;//权限标识符比如只有拥有这个标识的人才能看到“新增用户”按钮

    private Integer visible;//显示状态。1表示显示，0表示隐藏

    private Integer status;//数据状态。1表示正常，0表示禁用/停用

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    /** 子菜单列表（非数据库字段） */
    @TableField(exist = false)
    private List<SysMenu> children;
}
