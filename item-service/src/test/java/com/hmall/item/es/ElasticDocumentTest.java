package com.hmall.item.es;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hmall.item.domain.po.Item;
import com.hmall.item.domain.po.ItemDoc;
import com.hmall.item.service.IItemService;
import org.apache.http.HttpHost;
import org.elasticsearch.action.bulk.BulkRequest;
import org.elasticsearch.action.delete.DeleteRequest;
import org.elasticsearch.action.get.GetRequest;
import org.elasticsearch.action.get.GetResponse;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.update.UpdateRequest;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.common.xcontent.XContentType;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.util.List;

@SpringBootTest(properties = "spring.profiles.active=local")
public class ElasticDocumentTest {
    private RestHighLevelClient client;

    @Autowired
    private IItemService itemService;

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
    void testIndexDocument() throws IOException {
        // 0.准备文档数据
        // 0.1 根据id查询数据库数据
        Item item = itemService.getById(317578L);
        // 0.2 将数据库数据转为文档数据
        ItemDoc itemDoc = BeanUtil.copyProperties(item, ItemDoc.class);
        // 0.3 将文档数据转为JSON字符串
        String json = JSONUtil.toJsonStr(itemDoc);
        // 1.创建Request请求
        IndexRequest request = new IndexRequest("items").id(itemDoc.getId());
        // 2.准备请求的参数
        request.source(json, XContentType.JSON);
        // 3.客户端发送请求，获取响应结果
        client.index(request, RequestOptions.DEFAULT);
    }

    @Test
    void testGetDocument() throws IOException {
        // 1.创建索引请求
        GetRequest request = new GetRequest("items", "317578");
        // 2.执行请求
        GetResponse response = client.get(request, RequestOptions.DEFAULT);
        // 3.解析响应结果
        String json = response.getSourceAsString();
        // 4.将JSON字符串转为对象
        ItemDoc itemDoc = JSONUtil.toBean(json, ItemDoc.class);
        System.out.println("itemDoc = " + itemDoc);
    }

    @Test
    void testDeleteDocument() throws IOException {
        // 1.创建索引请求
        DeleteRequest request = new DeleteRequest("items", "317578");
        // 2.执行请求
        client.delete(request, RequestOptions.DEFAULT);
    }

    @Test
    void testUpdateDocument() throws IOException {
        // 1.创建索引请求
        UpdateRequest request = new UpdateRequest("items", "317578");
        // 2.准备请求的参数
        request.doc(
                "price", 25600,
                "sold", "20"
        );
        // 3.执行请求
        client.update(request, RequestOptions.DEFAULT);
    }

    @Test
    void testBulkDocument() throws IOException {
        int pageNo = 1, pageSize = 500;
        while (true) {
            // 1.准备文档数据
            Page<Item> page = itemService.lambdaQuery()
                    .eq(Item::getStatus, 1)
                    .page(Page.of(pageNo, pageSize));
            List<Item> records = page.getRecords();
            if (records == null || records.isEmpty()) {
                return;
            }
            // 2.创建bulk索引请求
            BulkRequest request = new BulkRequest();
            // 2.准备要批量提交的请求
            records.forEach(item -> {
                request.add(new IndexRequest("items")
                        .id(item.getId().toString())
                        .source(JSONUtil.toJsonStr(BeanUtil.copyProperties(item, ItemDoc.class)), XContentType.JSON));
            });
            // 3.发起bulk请求
            client.bulk(request, RequestOptions.DEFAULT);
            // 4.翻页
            pageNo++;
        }
    }
}
