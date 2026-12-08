
package com.ndedu.DTO.request;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
//前端接收用户输入的账号密码,再传给后端
//接收参数通常用 DTO，不要直接用数据库的实体类（Entity），防止前端传入非法字段（如角色权限）导致越权漏洞。
@Data
public class UserLoginRequestDTO {
    @NotBlank(message="用户名不能为空")
    private String username;
    @NotBlank(message="密码不能为空")
    private String password;
}
