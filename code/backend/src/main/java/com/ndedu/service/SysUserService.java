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

import java.util.ArrayList;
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
        SysUser user = sysUserMapper.selectOne(queryWrapper);

         //查询角色
        List<String> roles = sysRoleMapper.selectedRolrkeysByUserId(user.getId());
        //因为 roles（角色）这个信息，不在 sys_user 表里,现在要组装到查询的用户信息中

        user.setRoles(roles);

        System.out.println(user);
        
        //生成token
        String token = jwtUtils.generateToken(user.getId(),user.getUsername() );
        System.out.println(token);

        //根据登录的用户ID查询菜单,因为菜单有多个要用List来装
        List<SysMenu> menus = sysMenuMapper.selectMenusByUserId(user.getId());
        //上面那个散落的 List，变成真正的树形结构。
        List<SysMenu> menuTree = buildMenuTree(menus,0L);

        UserLoginResponseDTO userLoginResponseDTO = new UserLoginResponseDTO();
        userLoginResponseDTO.setToken(token);
        //convertMenuToDTO和convertUserInfoToDTO的作用就是把前端需要的数据拆出来放到UserInfo和List<Menu>这两个盒子里再返回给前端
        userLoginResponseDTO.setUserInfo(convertUserInfoToDTO(user));
        userLoginResponseDTO.setMenus(converMenuToDTO(menuTree));
        return null;
    }

    public List<SysMenu> buildMenuTree (List<SysMenu> menus ,Long parendId) {
        return menus.stream()//将List转为流方便链式操作
                .filter(m-> parendId.equals(m.getParentId()))//过滤将所有的顶级菜单挑出来
                .peek(m->m.setChildren(buildMenuTree(menus,m.getId())))//递归调用，将当前菜单IDm.getId()作为新的parendId传进去即第二级菜单，直到找不到子节点为止
                .sorted(Comparator.comparingInt(m->m.getSort() == null ? 0 :m.getSort()))//为了容错做了空指针保护
                .collect(Collectors.toList());//将流重新收集为一个List返回


    }
    //把查询到的菜单转换成前端需要的DTO类型
    private List<UserLoginResponseDTO.Menu> converMenuToDTO(List<SysMenu> menus) {
        if(menus == null || menus.isEmpty() )return new ArrayList<>();
        /**map 的作用：一对一映射转换。流水线上过来一个原始菜单（SysMenu），它就输出一个转换后的 DTO 菜单（Menu）。
         map 里的方法必须接收一个参数，并返回一个新的对象。convertSingleMenu(SysMenu sysMenu) 刚好接收一个 SysMenu，返回一个 Menu，完全吻合
        this 代表当前类（也就是 UserLoginResponseDTO 所在的 Service 类）
        它等价于下面这种 Lambda 表达式写法：.map(sysMenu -> this.convertSingleMenu(sysMenu))**/

        return menus.stream().map(this::convertSingleMenu).collect(Collectors.toList());
    }

    private UserLoginResponseDTO.Menu convertSingleMenu(SysMenu sysMenu) {
        UserLoginResponseDTO.Menu menu = new UserLoginResponseDTO.Menu();
        menu.setId(sysMenu.getId());
        menu.setMenuName(sysMenu.getMenuName());
        menu.setPath(sysMenu.getPath());
        menu.setSort(sysMenu.getSort());
        menu.setIcon(sysMenu.getIcon());
        menu.setComponent(sysMenu.getComponent());
        menu.setMenuType(sysMenu.getMenuType());
        menu.setPermission(sysMenu.getPermission());
        menu.setVisible(sysMenu.getVisible());
        menu.setStatus(sysMenu.getStatus());
        menu.setCreateTime(sysMenu.getCreateTime());
        menu.setUpdateTime(sysMenu.getUpdateTime());

        //递归转换子菜单
        if(sysMenu.getParentId() != null) {
            menu.setChildren(converMenuToDTO(sysMenu.getChildren()));
        }
        return menu;
    }
//user不是树形结构所以不用嵌套转换
    private UserLoginResponseDTO.UserInfo convertUserInfoToDTO(SysUser user) {
        UserLoginResponseDTO.UserInfo userInfo = new UserLoginResponseDTO.UserInfo();
        userInfo.setUsername(user.getUsername());
        userInfo.setNickname(userInfo.getNickname());
        userInfo.setAvatar(user.getAvatar());
        userInfo.setPhone(user.getPhone());
        userInfo.setEmail(user.getEmail());
        userInfo.setGender(user.getGender());
        user.setStatus(user.getStatus());
        user.setCreateTime(user.getCreateTime());
        user.setUpdateTime(user.getUpdateTime());
        userInfo.setRoles(user.getRoles());
        return userInfo;
    }
}
