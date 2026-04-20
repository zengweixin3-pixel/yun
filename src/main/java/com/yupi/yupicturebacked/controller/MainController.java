package com.yupi.yupicturebacked.controller;

import com.yupi.yupicturebacked.common.BaseResponse;
import com.yupi.yupicturebacked.common.ResultUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class MainController {
    /**
     * 健康检查接口
     *
     * @return 健康检查结果
     */
    @GetMapping("/health")
    public BaseResponse<String> health() {
        return ResultUtils.success("ok");
    }
}
