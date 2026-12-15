package com.itxinfei.search.listen;

import com.alibaba.fastjson.JSON;
import com.itxinfei.model.common.constants.ArticleConstants;
import co.elastic.clients.elasticsearch.ElasticsearchClient;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.StringReader;
import java.util.Map;

/**
 * 同步文章到 ES（Kafka 消费）
 */
@Component
@Slf4j
public class SyncArticleListener {

    @Autowired
    ElasticsearchClient client;

    @KafkaListener(topics = ArticleConstants.ARTICL_ES_SYNC_TOPIC_SIR)
    public void receiveMessage(String message) {

        if (StringUtils.isNotBlank(message)) {

            log.info("SyncArticleListener receiveMessage:{}", message);

            Map map = JSON.parseObject(message, Map.class);

            try {
                client.index(i -> i
                        .index("table")
                        .id(map.get("id").toString())
                        .withJson(new StringReader(message))
                );
            } catch (IOException e) {
                log.error("sync es error:{}", e.getMessage(), e);
            }
        }
    }
}
