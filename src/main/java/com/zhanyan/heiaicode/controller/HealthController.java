package com.zhanyan.heiaicode.controller;

import com.zhanyan.heiaicode.common.BaseResponse;
import com.zhanyan.heiaicode.common.ResultUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class HealthController {

    @RequestMapping("/check")
    public BaseResponse<String> check() {
        return ResultUtils.success("Ok");
    }
}
