package com.itxinfei.search.config;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.json.jackson.JacksonJsonpMapper;
import co.elastic.clients.transport.rest_client.RestClientTransport;
import lombok.Getter;
import lombok.Setter;
import org.apache.http.HttpHost;
import org.elasticsearch.client.RestClient;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * ES 客户端配置（ES 9.5.7：elasticsearch-java 新客户端，替代已废弃的 RestHighLevelClient）
 */
@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "elasticsearch")
public class ElasticSearchConfig {
    private String host;
    private int port;

    @Bean
    public ElasticsearchClient client(){
        RestClient lowLevel = RestClient.builder(
                new HttpHost(host, port, "http")
        ).build();
        RestClientTransport transport = new RestClientTransport(lowLevel, new JacksonJsonpMapper());
        return new ElasticsearchClient(transport);
    }
}
