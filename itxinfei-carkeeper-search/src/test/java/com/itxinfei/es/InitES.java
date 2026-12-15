package com.itxinfei.es;


import com.alibaba.fastjson.JSON;
import com.itxinfei.model.es.pojo.CatalogVo;
import com.itxinfei.model.shop.dtos.CatalogDto;
import com.itxinfei.search.SearchApplication;
import com.itxinfei.search.mapper.CatalogMapper;
import co.elastic.clients.elasticsearch.ElasticsearchClient;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.io.IOException;
import java.io.StringReader;
import java.util.List;

@SpringBootTest(classes = SearchApplication.class)
@RunWith(SpringRunner.class)
public class InitES {

    @Autowired
    ElasticsearchClient client;

    @Autowired
    CatalogMapper catalogMapper;

    @Test
    public void initMysqlToEs() throws IOException {
        int a = 0;
        int size = 200;
        while (true){

            List<CatalogVo> catalog = catalogMapper.findCatalog(new CatalogDto(), a, size);
            if (catalog.size() > 0){

                for (CatalogVo catalogVo : catalog) {
                    client.index(i -> i
                            .index("table")
                            .id(catalogVo.getId().toString())
                            .withJson(new StringReader(JSON.toJSONString(catalogVo)))
                    );
                }
                a+=size;
            }else{
                break;
            }
        }

}
}
