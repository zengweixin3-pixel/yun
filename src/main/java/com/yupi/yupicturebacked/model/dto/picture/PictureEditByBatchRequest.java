package com.yupi.yupicturebacked.model.dto.picture;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 *
 */
@Data
public class PictureEditByBatchRequest implements Serializable {

    /**
     * 图片 id 列表
     */
    private List<Long> pictureIdList;

    /**
     * 空间 id
     */
    private Long spaceId;

    /**
     * 分类
     */
    private String category;

    /**
     * 标签
     */
    private List<String> tags;
    /**
     * 名称规则
     */
    private String nameRule;

    /**
     * 序列化版本号，保证序列化/反序列化的兼容性
     */
    private static final long serialVersionUID = 1L;
}