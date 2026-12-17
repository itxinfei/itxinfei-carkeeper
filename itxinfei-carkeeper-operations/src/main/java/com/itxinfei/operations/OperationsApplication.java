package com.itxinfei.operations;

import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@MapperScan("com.itxinfei.operations.mapper")
public class OperationsApplication {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(OperationsApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(OperationsApplication.class, args);
        log.info("operations启动了...");
    }

    /**
     * mybatis-plus分页插件（MP 3.5.x InnerInterceptor 写法）
     */
    @Bean
    public MybatisPlusInterceptor paginationInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor());
        return interceptor;
    }
}
