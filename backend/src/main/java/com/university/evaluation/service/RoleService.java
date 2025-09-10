package com.university.evaluation.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.university.evaluation.entity.Role;

import java.util.List;

public interface RoleService extends IService<Role> {

    // 根据状态获取角色列表
    List<Role> getRolesByStatus(Integer status);

    // 批量删除角色
    boolean batchDeleteRoles(List<Long> roleIds);

    // 检查角色是否被使用
    boolean isRoleUsed(Long roleId);

    // 根据角色键获取角色
    Role getRoleByKey(String roleKey);

}