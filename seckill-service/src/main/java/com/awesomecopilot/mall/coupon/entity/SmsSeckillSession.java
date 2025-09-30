package com.awesomecopilot.mall.coupon.entity;

import com.awesomecopilot.orm.entity.BaseEntitySimple;
import jakarta.persistence.*;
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
@Entity
@Table(name = "sms_seckill_session")
public class SmsSeckillSession extends BaseEntitySimple {

    /**
     * 场次名称
     */
    @Column(name = "name", length = 200)
    private String name;

    /**
     * 每日开始时间
     */
    @Column(name = "start_time")
    private LocalDateTime startTime;

    /**
     * 每日结束时间
     */
    @Column(name = "end_time")
    private LocalDateTime endTime;

    /**
     * 启用状态
     */
    @Column(name = "status")
    private Boolean status;

    /**
     * 创建时间
     */
    @Column(name = "create_time")
    private LocalDateTime createTime;
}
    