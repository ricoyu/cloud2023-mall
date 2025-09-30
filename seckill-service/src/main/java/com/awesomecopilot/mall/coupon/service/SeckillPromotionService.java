package com.awesomecopilot.mall.coupon.service;

import com.awesomecopilot.common.spring.utils.BeanUtils;
import com.awesomecopilot.mall.coupon.dto.SmsSeckillSessionDTO;
import com.awesomecopilot.mall.coupon.dto.SmsSeckillSessionQueryDTO;
import com.awesomecopilot.mall.coupon.entity.SmsSeckillSession;
import com.awesomecopilot.orm.dao.CriteriaOperations;
import com.awesomecopilot.orm.dao.CriteriaQueryBuilder;
import com.awesomecopilot.orm.dao.EntityOperations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import static org.apache.commons.lang3.StringUtils.isNotBlank;

@Service
public class SeckillPromotionService {


	@Autowired
	private EntityOperations entityOperations;

	@Autowired
	private CriteriaOperations criteriaOperations;

	public List<SmsSeckillSession> queryPage(SmsSeckillSessionQueryDTO smsSeckillSessionQueryDTO) {
		CriteriaQueryBuilder queryBuilder = criteriaOperations.query(SmsSeckillSession.class);
		if (isNotBlank(smsSeckillSessionQueryDTO.getName())) {
			queryBuilder.like("name", smsSeckillSessionQueryDTO.getName());
		}
		if (smsSeckillSessionQueryDTO.getStatus() != null) {
			queryBuilder.eq("status", smsSeckillSessionQueryDTO.getStatus());
		}
		queryBuilder.desc("createTime");

		return queryBuilder.findPage(smsSeckillSessionQueryDTO.getPage());
	}

	@Transactional
	public Long saveSession(SmsSeckillSessionDTO seckillSessionDTO) {
		SmsSeckillSession seckillSession = BeanUtils.copyProperties(seckillSessionDTO, SmsSeckillSession.class);
		seckillSession.setCreateTime(LocalDateTime.now());
		entityOperations.save(seckillSession);
		return seckillSession.getId();
	}
}
