package com.university.evaluation.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("t_user")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String username; // 学号/工号
    private String password; // 加密密码
    private Long roleId;     // 角色ID
    private LocalDateTime createTime; // 创建时间
    private String realName; // 真实姓名
    private String email;    // 邮箱
    private String phone;    // 电话
    private Integer status;  // 状态：0-禁用，1-启用


}
