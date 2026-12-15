package com.itxinfei.search.service.impl;

import com.itxinfei.model.common.dtos.ResponseResult;
import com.itxinfei.model.common.enums.AppHttpCodeEnum;
import com.itxinfei.model.es.pojo.CatalogSearchDto;
import com.itxinfei.search.service.CatalogSearchService;
import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.query_dsl.Query;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.elasticsearch.core.search.Highlight;
import co.elastic.clients.elasticsearch.core.search.HighlightField;
import co.elastic.clients.elasticsearch.core.search.Hit;
import co.elastic.clients.util.NamedValue;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * ES 服务分页搜索（ES 9.5.7 elasticsearch-java 客户端）
 */
@Service
@Slf4j
public class CatalogSearchServiceImpl implements CatalogSearchService {

    @Autowired
    ElasticsearchClient client;

    /**
     * ES 服务分页搜索
     */
    @Override
    public ResponseResult search(CatalogSearchDto dto) {
        if (dto == null) {
            return ResponseResult.errorResult(AppHttpCodeEnum.PARAM_REQUIRE);
        }
        dto.checkParam();
        try {
            // bool 查询：各条件 match
            final int from = dto.getPage() < 1 ? 0 : dto.getPage() - 1;

            SearchResponse<Map> response = client.search(s -> {
                s.index("table")
                        .from(from)
                        .size(dto.getSize())
                        .query(Query.of(q -> q.bool(b -> {
                            if (dto.getName() != null) {
                                b.must(m -> m.match(mm -> mm.field("name").query(dto.getName())));
                            }
                            if (dto.getTypeSonName() != null) {
                                b.must(m -> m.match(mm -> mm.field("sonName").query(dto.getTypeSonName())));
                            }
                            if (dto.getTypeSonCode() != null) {
                                b.must(m -> m.match(mm -> mm.field("sonCode").query(dto.getTypeSonCode())));
                            }
                            if (dto.getTypeParentName() != null) {
                                b.must(m -> m.match(mm -> mm.field("parentName").query(dto.getTypeParentName())));
                            }
                        return b;
                    })))
                        .highlight(h -> h
                                .fields(
                                        NamedValue.of("name", HighlightField.of(f -> f
                                                .preTags("<font style=\"color:red\">")
                                                .postTags("</font>")
                                        ))
                                )
                        );
                    return s;
                }, Map.class);

            // 封装结果
            List<Map> resultList = new ArrayList<>();
            List<Hit<Map>> searchHits = response.hits().hits();
            for (Hit<Map> searchHit : searchHits) {
                Map<String, Object> sourceAsMap = searchHit.source();
                if (sourceAsMap == null) {
                    continue;
                }
                // 保留原始不带高亮的标题
                sourceAsMap.put("o_name", sourceAsMap.get("name"));
                List<String> fragments = searchHit.highlight() != null ? searchHit.highlight().get("name") : null;
                if (fragments != null && !fragments.isEmpty()) {
                    sourceAsMap.put("name", StringUtils.join(fragments));
                }
                resultList.add(sourceAsMap);
            }
            return ResponseResult.okResult(resultList);
        } catch (IOException e) {
            log.error("catalog search error:{}", e.getMessage(), e);
        }
        return ResponseResult.errorResult(AppHttpCodeEnum.DATA_NOT_EXIST);
    }
}
