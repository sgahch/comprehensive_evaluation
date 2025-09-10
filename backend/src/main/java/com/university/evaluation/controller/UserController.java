package com.university.evaluation.controller;
import com.university.evaluation.common.ResponseResult;
import com.university.evaluation.domain.dto.UpdateUserDTO;
import com.university.evaluation.domain.dto.UserRegisterDTO;
import com.university.evaluation.entity.User;
import com.university.evaluation.service.UserService;
import com.university.evaluation.utils.JwtUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
@RestController
@RequestMapping("/user")
@Tag(name = "用户管理", description = "提供用户认证、授权和个人信息管理相关的API接口")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;

    @Operation(summary = "用户登录接口", description = "用户身份认证，成功后返回JWT令牌和用户信息")
    @PostMapping("/login")
    public ResponseResult<?> login(
            @Parameter(name = "loginInfo", description = "登录信息，包含username和password字段", required = true) 
            @RequestBody Map<String, String> loginInfo) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginInfo.get("username"),
                            loginInfo.get("password")
                    )
            );
            SecurityContextHolder.getContext().setAuthentication(authentication);

            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            User user = userService.findByUsername(userDetails.getUsername());
            String token = jwtUtils.generateToken(userDetails);

            Map<String, Object> responseData = new HashMap<>();
            responseData.put("token", token);
            if (user != null) {
                user.setPassword(null);
            }
            responseData.put("user", user);
            responseData.put("roleId", user != null ? user.getRoleId() : null);

            return ResponseResult.success("登录成功", responseData);

        } catch (BadCredentialsException e) {
            return ResponseResult.failure(401, "用户名或密码错误");
        } catch (Exception e) {
            return ResponseResult.failure(500, "登录时发生内部错误: " + e.getMessage());
        }
    }

    @Operation(summary = "用户注册接口", description = "创建新的用户账户")
    @PostMapping("/register")
    public ResponseResult<User> register(
            @Parameter(name = "userRegisterDTO", description = "用户注册信息", required = true) 
            @RequestBody UserRegisterDTO userRegisterDTO) {
        return userService.register(userRegisterDTO);
    }

    @Operation(summary = "获取当前登录用户信息", description = "查询当前已认证用户的详细信息")
    @GetMapping("/info")
    public ResponseResult<User> getUserInfo() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getPrincipal())) {
            // [FIXED] 现在 ResponseResult.failure 返回 ResponseResult<T>，类型兼容
            return ResponseResult.failure(401, "用户未登录");
        }

        String username = authentication.getName();
        // [FIXED] 修正方法名大小写
        User user = userService.findByUsername(username);

        if (user != null) {
            user.setPassword(null);
            return ResponseResult.success("获取用户信息成功", user);
        }
        // [FIXED] 现在 ResponseResult.failure 返回 ResponseResult<T>，类型兼容
        return ResponseResult.failure(404, "用户不存在");
    }

    @Operation(summary = "修改当前登录用户信息", description = "更新当前已认证用户的个人资料")
    @PutMapping("/info")
    public ResponseResult<Void> updateUserInfo(
            @Parameter(name = "updateUserDTO", description = "更新的用户信息", required = true) 
            @RequestBody UpdateUserDTO updateUserDTO) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        User currentUser = userService.findByUsername(currentUsername);
        if (currentUser == null) {
            return ResponseResult.failure(401, "用户不存在或未登录");
        }
        return userService.updateUserInfo(currentUser.getId(), updateUserDTO);
    }

    @Operation(summary = "修改当前登录用户密码", description = "更新当前已认证用户的密码")
    @PutMapping("/password")
    public ResponseResult<Void> updatePassword(
            @Parameter(name = "passwordInfo", description = "密码信息，包含oldPassword和newPassword字段", required = true) 
            @RequestBody Map<String, Object> passwordInfo) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        User currentUser = userService.findByUsername(currentUsername);
        if (currentUser == null) {
            return ResponseResult.failure(401, "用户不存在或未登录");
        }
        String oldPassword = (String) passwordInfo.get("oldPassword");
        String newPassword = (String) passwordInfo.get("newPassword");
        return userService.updatePassword(currentUser.getId(), oldPassword, newPassword);
    }

    @Operation(summary = "忘记密码接口", description = "用户忘记密码时的重置请求")
    @PostMapping("/forgot-password")
    public ResponseResult<String> forgotPassword(
            @Parameter(name = "forgotInfo", description = "找回密码相关信息", required = true) 
            @RequestBody Map<String, String> forgotInfo) {
        // TODO: 实现具体的忘记密码业务逻辑
        return ResponseResult.success("如果账户存在，密码重置指令已发送", null);
    }

    @Operation(summary = "登出接口", description = "用户退出登录，清除认证信息")
    @PostMapping("/logout")
    public ResponseResult<Void> logout() {
        // TODO: 如果需要，实现JWT黑名单等逻辑
        // 清除安全上下文
        SecurityContextHolder.clearContext();
        return ResponseResult.success("登出成功");
    }

    @Operation(summary = "获取通知列表", description = "查询用户的通知消息列表")
    @GetMapping("/notifications")
    public ResponseResult<String> getNotifications() {
        // TODO: 实现获取通知的业务逻辑
        return ResponseResult.success("返回通知列表数据", "通知列表数据");
    }

    @Operation(summary = "标记通知为已读", description = "将指定的通知标记为已读状态")
    @PutMapping("/notifications/{id}/read")
    public ResponseResult<Void> markNotificationAsRead(
            @Parameter(name = "id", description = "通知ID", required = true) 
            @PathVariable Long id) {
        // TODO: 实现标记已读的业务逻辑
        return ResponseResult.success("通知已标记为已读");
    }

    @Operation(summary = "批量标记通知为已读", description = "将所有通知标记为已读状态")
    @PutMapping("/notifications/read-all")
    public ResponseResult<Void> markAllNotificationsAsRead() {
        // TODO: 实现全部标记已读的业务逻辑
        return ResponseResult.success("所有通知已标记为已读");
    }

    @Operation(summary = "重置密码", description = "通常由管理员操作，重置指定用户的密码")
    @PutMapping("/password/reset")
// @PreAuthorize("hasRole('ADMIN')") // 推荐：使用方法级安全注解限制只有管理员能调用
    public ResponseResult<Void> resetPassword(
            @Parameter(name = "resetInfo", description = "重置密码信息，包含userId和newPassword字段", required = true) 
            @RequestBody Map<String, Object> resetInfo) {
        Long userId = Long.parseLong(resetInfo.get("userId").toString());
        String newPassword = (String) resetInfo.get("newPassword");
        return userService.resetPassword(userId, newPassword);
    }
}