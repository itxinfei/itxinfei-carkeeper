package com.itxinfei.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(basePackages = "com.itxinfei.feigns")
public class ItxinfeiFeignAutoConfiguration {
}