package com.awesomecopilot.mall.coupon.controller;

import com.awesomecopilot.common.lang.vo.Result;
import com.awesomecopilot.common.lang.vo.Results;
import com.awesomecopilot.mall.coupon.dto.SmsSeckillSessionDTO;
import com.awesomecopilot.mall.coupon.dto.SmsSeckillSessionQueryDTO;
import com.awesomecopilot.mall.coupon.entity.SmsSeckillSession;
import com.awesomecopilot.mall.coupon.service.SeckillPromotionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 秒杀活动
 * <p/>
 * Copyright: Copyright (c) 2025-09-15 16:22
 * <p/>
 * Company: Sexy Uncle Inc.
 * <p/>

 * @author Rico Yu  ricoyu520@gmail.com
 * @version 1.0
 */
@RestController
@RequestMapping("/coupon/seckill-promotion")
public class SeckillPromotionController {

	@Autowired
	private SeckillPromotionService seckillPromotionService;

	@PostMapping("/list")
	public Result<List<SmsSeckillSession>> list(@RequestBody SmsSeckillSessionQueryDTO smsSeckillSessionQueryDTO) {
		List<SmsSeckillSession> smsSeckillSessions = seckillPromotionService.queryPage(smsSeckillSessionQueryDTO);
		Result<List<SmsSeckillSession>> result =
				Results.<List<SmsSeckillSession>>success().data(smsSeckillSessions).build();
		//在返回前PageResultAspect会将更新了分页结果的page对象set进result
		return result;
	}

	@PostMapping("/session")
	public Result<Long> saveSession(@RequestBody @Valid SmsSeckillSessionDTO smsSeckillSessionDTO) {
		long id = seckillPromotionService.saveSession(smsSeckillSessionDTO);
		return Results.<Long>success().data(id).build();
	}
}
