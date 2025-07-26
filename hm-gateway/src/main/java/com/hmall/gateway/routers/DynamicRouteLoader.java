package com.hmall.gateway.routers;

import cn.hutool.json.JSONUtil;
import com.alibaba.cloud.nacos.NacosConfigManager;
import com.alibaba.nacos.api.config.listener.Listener;
import com.alibaba.nacos.api.exception.NacosException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.route.RouteDefinition;
import org.springframework.cloud.gateway.route.RouteDefinitionWriter;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import javax.annotation.PostConstruct;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;

@Slf4j
@Component
@RequiredArgsConstructor
public class DynamicRouteLoader {
    // 读取Nacos配置，以及创建监听器，监听Nacos配置是否修改
    private final NacosConfigManager nacosConfigManager;
    // 动态路由的写入器，用于更新路由表，路由类型是RouteDefinition
    private final RouteDefinitionWriter routeDefinitionWriter;
    // 配置信息的id和group
    private final String dataId = "gateway-routes.json";
    private final String group = "DEFAULT_GROUP";
    // 路由id集合，用于记录当前路由表中的所有路由id，方便下一次更新时删除
    private final Set<String> routeIds = new HashSet<>();


    @PostConstruct
    public void initRouteConfigListener() throws NacosException {
        // 1.项目启动时，先拉取一次配置，并且添加配置监听器
        String configInfo = nacosConfigManager.getConfigService()
                .getConfigAndSignListener(dataId, group, 5000, new Listener() {
                    @Override
                    public Executor getExecutor() {
                        return null;
                    }

                    @Override
                    public void receiveConfigInfo(String configInfo) {
                        // 2.监听到配置变更，需要去更新路由表
                        updateConfigInfo(configInfo);
                    }
                });
        // 3.第一次读取到配置，也需要更新到路由表
        updateConfigInfo(configInfo);
    }

    public void updateConfigInfo(String configInfo) {
        log.info("监听到配置信息:{}", configInfo);
        // 1.1 删除之前的路由信息
        routeIds.forEach(routeId -> {
            routeDefinitionWriter.delete(Mono.just(routeId)).subscribe();
        });
        // 1.2 清空路由id集合
        routeIds.clear();
        // 2.解析配置信息，转换为RouteDefinition对象，其中configInfo为JSON格式字符串
        JSONUtil.toList(configInfo, RouteDefinition.class).forEach(routeDefinition -> {
            // 3.更新新的路由表
            routeDefinitionWriter.save(Mono.just(routeDefinition)).subscribe();
            // 4.记录路由id，便于下一次更新时删除
            routeIds.add(routeDefinition.getId());
        });
    }
}
