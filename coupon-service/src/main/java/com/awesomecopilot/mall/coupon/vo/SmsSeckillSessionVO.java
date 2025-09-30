package com.awesomecopilot.mall.coupon.vo;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 秒杀活动场次
 * 对应数据库表：sms_seckill_session
 * <p/>
 * Copyright: Copyright (c) 2025-09-12 19:55
 * <p/>
 * Company: Sexy Uncle Inc.
 * <p/>

 * @author Rico Yu  ricoyu520@gmail.com
 * @version 1.0
 */
@Data
public class SmsSeckillSessionVO {

    /**
     * id
     */
    private Long id;

    /**
     * 场次名称
     */
    private String name;

    /**
     * 每日开始时间
     */
    private LocalDateTime startTime;

    /**
     * 每日结束时间
     */
    private LocalDateTime endTime;

    /**
     * 启用状态
     */

    private Boolean status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
    