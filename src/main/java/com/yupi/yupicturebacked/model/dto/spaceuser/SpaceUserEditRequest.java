package com.yupi.yupicturebacked.model.dto.spaceuser;

import lombok.Data;

import java.io.Serializable;

/**
 * @author 29621
 * @description 针对表【space_user(空间用户关联表)】的数据库操作Service
 * @createDate 2026-02-04 14:55:10
 * 编辑空间成员请求
 */
@Data
public class SpaceUserEditRequest implements Serializable {

    /**
     * id
     */
    private Long id;

    /**
     * 空间角色：viewer/editor/admin
     */
    private String spaceRole;

    private static final long serialVersionUID = 1L;
}