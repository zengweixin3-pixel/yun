package com.yupi.yupicturebacked.model.dto.picture;

import com.yupi.yupicturebacked.common.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class PictureQueryRequest extends PageRequest implements Serializable {

    private Long id;
    private String name;
    private String introduction;
    private String category;
    private List<String> tags;
    private Long picSize;
    private Integer picWidth;
    private Integer picHeight;
    private Double picScale;
    private String picFormat;
    private String searchText;
    private Long userId;
    //审核状态
    private Integer reviewStatus;
    //审核信息
    private String reviewMessage;
    //审核人Id
    private Long reviewerId;
    //审核时间
    private Date reviewTime;
    //空间Id
    private Long spaceId;
    //是否查询空空间图片
    private boolean nullSpaceId;

    private Date startEditTime;
    private Date endEditTime;


    private static final long serialVersionUID = 1L;
}
