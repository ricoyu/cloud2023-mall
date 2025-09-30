package com.awesomecopilot.mall.coupon.config;

import com.awesomecopilot.orm.dao.JpaDao;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JpaConfig {

	@Bean
	public JpaDao jpaDao() {
		return new JpaDao();
	}
}
