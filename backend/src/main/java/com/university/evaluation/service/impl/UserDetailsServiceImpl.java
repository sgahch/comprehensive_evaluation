package com.university.evaluation.service.impl;

import com.university.evaluation.entity.Role;
import com.university.evaluation.entity.User;
import com.university.evaluation.mapper.RoleMapper;
import com.university.evaluation.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleMapper roleMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. 从数据库中查询用户信息
        User user = userService.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("用户名或密码错误");
        }

        // 2. 构建用户的权限列表
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();

        // 3. 通过roleId获取角色信息，并添加到权限列表
        // 角色键(roleKey)通常以 "ROLE_" 开头，这是Spring Security的惯例
        if (user.getRoleId() != null) {
            Role role = roleMapper.selectById(user.getRoleId());
            if (role != null && role.getRoleKey() != null && !role.getRoleKey().trim().isEmpty()) {
                // 例如 roleKey = "admin", 我们添加 "ROLE_ADMIN"
                authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getRoleKey().toUpperCase()));
            }
        }

        // 即使没有特定角色，也可以给一个默认权限
        if (authorities.isEmpty()) {
            authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
        }


        // 4. [FIXED] 返回Spring Security需要的UserDetails对象
        // 补上了第一个布尔值参数 `enabled`
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                user.getStatus() != null && user.getStatus() == 1, // enabled (账户是否启用)
                true,                                              // accountNonExpired (账户是否未过期)
                true,                                              // credentialsNonExpired (凭证是否未过期)
                true,                                              // accountNonLocked (账户是否未锁定)
                authorities                                        // 用户的权限列表
        );
    }
}