package com.university.evaluation.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.university.evaluation.common.ResponseResult;
import com.university.evaluation.domain.dto.UpdateUserDTO;
import com.university.evaluation.domain.dto.UserRegisterDTO;
import com.university.evaluation.entity.User;
import com.university.evaluation.mapper.UserMapper;
import com.university.evaluation.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User login(String username, String password) {
        User user = userMapper.findByUsername(username);
        if (user == null) {
            throw new BadCredentialsException("用户名或密码错误");
        }
        // [REMOVED] 移除了对 status 的检查
         if (user.getStatus() != 1) {
             throw new BadCredentialsException("账号已被禁用，请联系管理员");
         }
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new BadCredentialsException("用户名或密码错误");
        }
        return user;
    }

    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    @Override
    public ResponseResult<Void> updatePassword(Long userId, String oldPassword, String newPassword) {
        User user = getById(userId);
        if (user != null && passwordEncoder.matches(oldPassword, user.getPassword())) {
            user.setPassword(passwordEncoder.encode(newPassword));
            boolean success = updateById(user);
            return success ? ResponseResult.success("密码修改成功") : ResponseResult.failure("密码修改失败，请稍后再试");
        }
        return ResponseResult.failure(400, "原密码错误");
    }

    @Override
    public ResponseResult<Void> resetPassword(Long userId, String newPassword) {
        User user = getById(userId);
        if (user != null) {
            user.setPassword(passwordEncoder.encode(newPassword));
            boolean success = updateById(user);
            return success ? ResponseResult.success("密码重置成功") : ResponseResult.failure("密码重置失败，请稍后再试");
        }
        return ResponseResult.failure(404, "用户不存在");
    }

    @Override
    public ResponseResult<User> register(UserRegisterDTO userRegisterDTO) {
        if (userIsExist(userRegisterDTO.getUsername())) {
            return new ResponseResult<>(409, "用户名已存在", null);
        }
        User user = new User();
        user.setUsername(userRegisterDTO.getUsername());
        user.setPassword(passwordEncoder.encode(userRegisterDTO.getPassword()));
        user.setCreateTime(LocalDateTime.now());
        // [REMOVED] 移除了对 status 的设置
        // user.setStatus(1);
        user.setRealName("新用户");
        boolean success = save(user);
        if (success) {
            user.setPassword(null);
            return ResponseResult.success("注册成功", user);
        } else {
            return new ResponseResult<>(500, "注册失败，请稍后再试", null);
        }
    }

    @Override
    public ResponseResult<Void> updateUserInfo(Long userId, UpdateUserDTO updateUserDTO) {
        User existingUser = getById(userId);
        if (existingUser == null) {
            return ResponseResult.failure(404, "用户不存在");
        }
        existingUser.setRealName(updateUserDTO.getRealName());
        existingUser.setEmail(updateUserDTO.getEmail());
        existingUser.setPhone(updateUserDTO.getPhone());
        boolean success = updateById(existingUser);
        return success ? ResponseResult.success("用户信息更新成功") : ResponseResult.failure("用户信息更新失败");
    }

    private boolean userIsExist(String username) {
        return userMapper.exists(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<User>()
                        .eq(User::getUsername, username)
        );
    }
}