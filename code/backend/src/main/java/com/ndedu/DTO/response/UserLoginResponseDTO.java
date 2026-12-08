package com.ndedu.DTO.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

//后端返回给前端登录成功后的 Token、用户信息和菜单(需要渲染的信息)
@Data
public class UserLoginResponseDTO {
    private List<Menu> menus;
    private String token;
    private UserInfo userInfo;
    // 菜单返回的实体类
    @Data
    public static class Menu {
        private Long id;
        private Long parentId;
        private String menuName;
        private String path;
        private String component;
        private String icon;
        private Integer sort;
        private String menuType;
        private String permission;
        private Integer visible;
        private Integer status;
        private LocalDateTime createTime;
        private LocalDateTime updateTime;
        private List<Menu> children;
    }
    // 用户返回的实体类
    @Data
    public static class UserInfo {
        private Long id;
        private String username;
        private String nickname;
        private String phone;
        private String email;
        private String avatar;
        private Integer gender;
        private Integer status;
        private LocalDateTime createTime;
        private LocalDateTime updateTime;
        private List<String> roles;
    }
}
