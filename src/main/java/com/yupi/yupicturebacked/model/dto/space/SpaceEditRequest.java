package com.yupi.yupicturebacked.model.dto.space;

import java.io.Serializable;

import lombok.Data;

/**
 * 空间编辑请求
 */
@Data
public class SpaceEditRequest implements Serializable {

    /**
     * 空间 id
     */
    private Long id;

    /**
     * 空间名称
     */
    private String spaceName;

    private static final long serialVersionUID = 1L;
}