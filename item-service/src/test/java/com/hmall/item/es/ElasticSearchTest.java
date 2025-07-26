package com.hmall.item.es;

import cn.hutool.json.JSONUtil;
import com.hmall.item.domain.po.ItemDoc;
import org.apache.http.HttpHost;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.SearchHits;
import org.elasticsearch.search.aggregations.Aggregation;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.Aggregations;
import org.elasticsearch.search.aggregations.bucket.terms.Terms;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightBuilder;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightField;
import org.elasticsearch.search.sort.SortOrder;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class ElasticSearchTest {
    private RestHighLevelClient client;

    @BeforeEach
    public void setUp() {
        client = new RestHighLevelClient(RestClient.builder(
                HttpHost.create("http://172.28.113.36:9200")));
    }

    @AfterEach
    public void tearDown() throws IOException {
        if (client != null) {
            client.close();
        }
    }

    @Test
    void testMatchAll() throws IOException {
        // 1.创建索引请求
        SearchRequest request = new SearchRequest("items");
        // 2.组织DSL参数
        request.source()
                .query(QueryBuilders.boolQuery()
                        .must(QueryBuilders.matchQuery("name", "脱脂牛奶"))
                        .filter(QueryBuilders.termQuery("brand", "德亚"))
                        .filter(QueryBuilders.rangeQuery("price").lt(30000)));
        // 3.发送请求
        SearchResponse response = client.search(request, RequestOptions.DEFAULT);
        // 4.解析响应结果
        parseResponseResult(response);
    }

    @Test
    void testSortAndPage() throws IOException {
        // 0.模拟前端传递的分页参数
        int pageNo = 1, pageSize = 5;
        // 1.创建索引请求
        SearchRequest request = new SearchRequest("items");
        // 2.组织DSL参数
        request.source().query(QueryBuilders.matchAllQuery())  // 2.1query条件
                .sort("sold", SortOrder.DESC)  // 2.2排序
                .sort("price", SortOrder.ASC)
                .from((pageNo - 1) * pageSize).size(pageSize);  // 2.3分页
        // 3.发送请求
        SearchResponse response = client.search(request, RequestOptions.DEFAULT);
        // 4.解析响应结果
        parseResponseResult(response);
    }

    @Test
    void testHighlight() throws IOException {
        // 0.模拟前端传递的分页参数
        int pageNo = 1, pageSize = 5;
        // 1.创建索引请求
        SearchRequest request = new SearchRequest("items");
        // 2.组织DSL参数
        request.source().query(QueryBuilders.matchQuery("name", "脱脂牛奶"))  // 2.1query条件
                .highlighter(new HighlightBuilder().field("name").preTags("<em>").postTags("</em>"));
        // 3.发送请求
        SearchResponse response = client.search(request, RequestOptions.DEFAULT);
        // 4.解析响应结果
        parseResponseResult(response);
    }

    @Test
    void testAggregation() throws IOException {
        // 0.模拟前端传递的分页参数
        int pageNo = 1, pageSize = 5;
        // 1.创建索引请求
        SearchRequest request = new SearchRequest("items");
        // 2.组织DSL参数
        String bradAggName = "brandAgg";
        request.source()
                .size(0)
                .aggregation(AggregationBuilders
                        .terms(bradAggName)
                        .field("brand")
                        .size(10));
        // 3.发送请求
        SearchResponse response = client.search(request, RequestOptions.DEFAULT);
        // 4.解析响应结果
        Aggregations aggregations = response.getAggregations();
        // 4.1根据聚合名称获取聚合结果
        Terms brandTerms = aggregations.get(bradAggName);
        // 4.2获取buckets
        List<? extends Terms.Bucket> buckets = brandTerms.getBuckets();
        // 4.3遍历获取每一个bucket
        for (Terms.Bucket bucket : buckets) {
            // 4.3.1获取key和doc_count
            System.out.printf("%s:%d%n", bucket.getKeyAsString(), bucket.getDocCount());
        }
    }

    private static void parseResponseResult(SearchResponse response) {
        SearchHits searchHits = response.getHits();
        // 4.1总条数
        long total = Objects.requireNonNull(searchHits.getTotalHits()).value;
        System.out.println("total =" + total);
        // 4.2命中的数据
        SearchHit[] hits = searchHits.getHits();
        for (SearchHit hit : hits) {
            // 4.2.1获取source结果
            String json = hit.getSourceAsString();
            // 4.2.2转成对象
            ItemDoc itemDoc = JSONUtil.toBean(json, ItemDoc.class);
            // 4.3处理高亮结果
            Map<String, HighlightField> highlightFields = hit.getHighlightFields();
            if (highlightFields != null && !highlightFields.isEmpty()) {
                // 4.3.1根据高亮字段名获取高亮结果
                HighlightField hf = highlightFields.get("name");
                // 4.3.2获取高亮结果，覆盖非高亮结果
                String hfName = hf.getFragments()[0].string();
                itemDoc.setName(hfName);
            }
            System.out.println("itemDoc = " + itemDoc);
            System.out.println("itemDoc = " + highlightFields);
        }
    }
}
