package com.yupi.yupicturebacked.api.imagesearch.model;

import lombok.Data;

/**
 * 图片搜索结果
 */
@Data
public class ImageSearchResult {
    /**
     * 缩略图URL
     */
    private String thumbUrl;
    /**
     * 完整图URL
     */
    private String fromUrl;
}
