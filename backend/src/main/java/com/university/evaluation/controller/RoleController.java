package com.university.evaluation.controller;

import com.university.evaluation.entity.Role;
import com.university.evaluation.service.RoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/role")
@Tag(name = "角色管理", description = "提供角色相关的API接口")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @Operation(summary = "获取所有角色", description = "查询系统中所有的角色信息")
    @GetMapping
    public ResponseEntity<?> getAllRoles() {
        List<Role> roles = roleService.list();
        return ResponseEntity.ok(roles);
    }

    @Operation(summary = "根据ID获取角色", description = "查询指定ID的角色详情")
    @GetMapping("/{roleId}")
    public ResponseEntity<?> getRoleById(
            @Parameter(name = "roleId", description = "角色ID", required = true) 
            @PathVariable Long roleId) {
        Role role = roleService.getById(roleId);
        if (role != null) {
            return ResponseEntity.ok(role);
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "添加角色", description = "创建新的角色")
    @PostMapping
    public ResponseEntity<?> addRole(
            @Parameter(name = "role", description = "角色信息", required = true) 
            @RequestBody Role role) {
        boolean saved = roleService.save(role);
        if (saved) {
            return ResponseEntity.ok(role);
        }
        return ResponseEntity.badRequest().body("添加角色失败");
    }

    @Operation(summary = "更新角色", description = "更新指定ID的角色信息")
    @PutMapping("/{roleId}")
    public ResponseEntity<?> updateRole(
            @Parameter(name = "roleId", description = "角色ID", required = true) 
            @PathVariable Long roleId,
            @Parameter(name = "role", description = "更新后的角色信息", required = true) 
            @RequestBody Role role) {
        role.setId(roleId);
        boolean updated = roleService.updateById(role);
        if (updated) {
            return ResponseEntity.ok(role);
        }
        return ResponseEntity.badRequest().body("更新角色失败");
    }

    @Operation(summary = "删除角色", description = "删除指定ID的角色")
    @DeleteMapping("/{roleId}")
    public ResponseEntity<?> deleteRole(
            @Parameter(name = "roleId", description = "角色ID", required = true) 
            @PathVariable Long roleId) {
        boolean deleted = roleService.removeById(roleId);
        if (deleted) {
            return ResponseEntity.ok("角色删除成功");
        }
        return ResponseEntity.badRequest().body("角色删除失败");
    }

    @Operation(summary = "根据状态获取角色", description = "查询指定状态的角色列表")
    @GetMapping("/status/{status}")
    public ResponseEntity<?> getRolesByStatus(
            @Parameter(name = "status", description = "角色状态，0表示禁用，1表示启用", required = true) 
            @PathVariable Integer status) {
        List<Role> roles = roleService.getRolesByStatus(status);
        return ResponseEntity.ok(roles);
    }

}