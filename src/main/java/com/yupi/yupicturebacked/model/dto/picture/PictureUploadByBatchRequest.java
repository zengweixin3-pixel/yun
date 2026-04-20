package com.yupi.yupicturebacked.model.dto.picture;

import lombok.Data;

import java.io.Serializable;

/**
 * 批量上传图片请求
 *
 * @author <a href="https://github.com/liuyueyi">yiHui</a>
 * @date 2023-12-25
 */
@Data
public class PictureUploadByBatchRequest implements Serializable {

    //关键词
    private String searchText;
    //抓取数量
    private Integer count = 10;

    //图片名称前缀
    private String namePrefix;

    private static final long serialVersionUID = 1L;
}
