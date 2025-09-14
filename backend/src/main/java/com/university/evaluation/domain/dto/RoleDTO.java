package com.university.evaluation.domain.dto;

import lombok.Data;
/**
 * 角色信息传输对象
 */
@Data
public class RoleDTO {
    private Long id;
    private String roleName;
    private String roleKey;
    private String description;
    private Integer status;

}
