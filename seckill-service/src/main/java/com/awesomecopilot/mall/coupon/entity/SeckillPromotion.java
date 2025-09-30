package com.awesomecopilot.mall.coupon.entity;

import com.awesomecopilot.orm.entity.BaseEntitySimple;
import lombok.Data;
import jakarta.persistence.*;
import java.util.Date;

@Data
@Entity
@Table(name = "sms_seckill_promotion")
public class SeckillPromotion extends BaseEntitySimple {

    @Column(name = "title", length = 255)
    private String title;

    @Column(name = "start_time")
    private Date startTime;

    @Column(name = "end_time")
    private Date endTime;

    @Column(name = "status")
    private Integer status;

    @Column(name = "create_time")
    private Date createTime;

    @Column(name = "user_id")
    private Long userId;
}
    