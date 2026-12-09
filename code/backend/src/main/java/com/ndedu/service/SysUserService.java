package com.ndedu.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ndedu.DTO.response.UserLoginResponseDTO;
import com.ndedu.entity.SysMenu;
import com.ndedu.entity.SysUser;
import com.ndedu.mapper.SysMenuMapper;
import com.ndedu.mapper.SysRoleMapper;
import com.ndedu.mapper.SysUserMapper;
import com.ndedu.utils.JwtUtils;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.stream.Collectors;
import java.util.List;


// 处理业务逻辑
@Service
public class SysUserService {
    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private SysRoleMapper sysRoleMapper;
    
    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private SysMenuMapper sysMenuMapper;

    public UserLoginResponseDTO login(String username,String password ) {
        //构建查询条件
        LambdaQueryWrapper<SysUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysUser::getUsername,username).eq(SysUser::getPassword,password);
        // 调用MP api查询用户
        SysUser sysUser = sysUserMapper.selectOne(queryWrapper);

         //查询角色
        List<String> roles = sysRoleMapper.selectedRolrkeysByUserId(sysUser.getId());
        //因为 roles（角色）这个信息，不在 sys_user 表里,现在要组装到查询的用户信息中

        sysUser.setRoles(roles);

        System.out.println(sysUser);
        
        //生成token
        String token = jwtUtils.generateToken(sysUser.getId(),sysUser.getUsername() );
        System.out.println(token);

        //根据用户查询菜单,因为菜单有多个要用List来装
        List<SysMenu> menus = sysMenuMapper.selectMenusByUserId(sysUser.getId());
        sysUser.setMenus(menus);

        return null;
    }

    public List<SysMenu> buildMenuTree (List<SysMenu> menus ,Long parendId) {
        return menus.stream()//将List转为流方便链式操作
                .filter(m-> parendId.equals(m.getParentId()))//过滤将所有的顶级菜单挑出来
                .peek(m->m.setChildren(buildMenuTree(menus,m.getId())))//递归调用，将当前菜单IDm.getId()作为新的parendId传进去即第二级菜单，直到找不到子节点为止
                .sorted(Comparator.comparingInt(m->m.getSort() == null ? 0 :m.getSort()))//为了容错做了空指针保护
                .collect(Collectors.toList());//将流重新收集为一个List返回


    }
}
