package com.ndedu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ndedu.entity.SysRole;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SysRoleMapper extends BaseMapper<SysRole> {
//    动态代理：MyBatis 发现你调用了这个接口方法，它会拦截这个调用。
//    解析 SQL：它找到该方法头上的 @Select 注解，拿到里面的 SQL 语句。
//    参数绑定：把传入的 1L 绑定到 SQL 里的 #{userId} 上。
//    执行查询：去数据库执行 SELECT r.role_key FROM ... WHERE ur.user_id = 1。
//    结果映射：数据库返回了比如 ['admin', 'common'] 两个结果集。MyBatis 发现方法的返回值是 List<String>，就把这两个结果直接转成两个 String，放进一个 ArrayList 返回给你。
//    ⚠️ 进阶避坑建议（企业级规范）
    @Select("SELECT r.role_key FROM sys_role r " +
            "INNER JOIN sys_user_role ur ON r.id = ur.role_id" +
            " WHERE ur.user_id = #{userId}")
    List<String> selectedRolrkeysByUserId(Long userId);

}
