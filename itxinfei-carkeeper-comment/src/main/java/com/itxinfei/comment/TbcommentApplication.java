package com.itxinfei.comment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//@EnableDiscoveryClient//nos
//@ServletComponentScan//spring容器
//@EnableFeignClients//feign
public class TbcommentApplication {

    public static void main(String[] args) {
        SpringApplication.run(TbcommentApplication.class,args);
    }

}
