package com.scsa.ep.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("com.scsa.ep.mapper")
public class MyBatisConfig {
}
