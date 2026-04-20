package com.yupi.yupicturebacked.model.vo;


import lombok.Data;

import java.util.List;

@Data
public class PictureTagCategory {

    private List<String> tags;

    private List<String> categoryList;

    public void setTagList(List<String> tagList) {

        this.tags = tagList;
    }
}
