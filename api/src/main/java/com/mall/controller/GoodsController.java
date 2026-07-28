package com.mall.controller;

import com.mall.vo.ResultVO;
import io.swagger.annotations.Api;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
@RequestMapping("/goods")
@Api(value = "商品管理接口", tags = "商品管理")
public class GoodsController {
    @RequestMapping(value = "/add", method = RequestMethod.POST)
    public ResultVO addGoods() {
        return null;
    }
}
