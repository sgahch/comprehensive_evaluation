package com.university.evaluation.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;

@Data
@TableName("t_role")
public class Role implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String roleName;    // 角色名称 (例如: 管理员)
    private String roleKey;     // 角色权限字符串 (例如: admin)
    private String description; // 角色描述
    private Integer status;     // 状态：0-禁用，1-启用
}