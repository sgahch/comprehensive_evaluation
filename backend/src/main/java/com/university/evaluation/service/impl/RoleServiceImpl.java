package com.university.evaluation.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.university.evaluation.entity.Role;
import com.university.evaluation.entity.User;
import com.university.evaluation.mapper.RoleMapper;
import com.university.evaluation.mapper.UserMapper;
import com.university.evaluation.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<Role> getRolesByStatus(Integer status) {
        QueryWrapper<Role> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", status);
        return list(queryWrapper);
    }

    @Override
    public boolean batchDeleteRoles(List<Long> roleIds) {
        // 先检查这些角色是否被使用
        for (Long roleId : roleIds) {
            if (isRoleUsed(roleId)) {
                // 如果有角色被使用，则不进行批量删除
                return false;
            }
        }
        return removeByIds(roleIds);
    }

    @Override
    public boolean isRoleUsed(Long roleId) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("role_id", roleId);
        return userMapper.selectCount(queryWrapper) > 0;
    }

    @Override
    public Role getRoleByKey(String roleKey) {
        QueryWrapper<Role> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("role_key", roleKey);
        return getOne(queryWrapper);
    }

}