package com.awesomecopilot.mall.coupon.dto;

import com.awesomecopilot.orm.entity.BaseEntitySimple;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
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
public class SmsSeckillSessionDTO {

    /**
     * id
     */
    private Long id;

    /**
     * 场次名称
     */
    @NotEmpty(message = "场次名称不能为空")
    @Size(max = 200, message = "场次名称不能超过200个字符")
    private String name;

    /**
     * 每日开始时间
     */
    @NotNull(message = "开始时间不能为空")
    private LocalDateTime startTime;

    /**
     * 每日结束时间
     */
    @NotNull(message = "结束时间不能为空")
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
    