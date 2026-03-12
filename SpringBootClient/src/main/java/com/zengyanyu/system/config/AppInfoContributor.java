package com.zengyanyu.system.config;

import org.springframework.boot.actuate.info.Info;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.stereotype.Component;

import java.util.HashMap;

/**
 * 应用信息贡献者
 */
@Component
public class AppInfoContributor implements InfoContributor {

    @Override
    public void contribute(Info.Builder builder) {
        // 构建继承结构的信息
        builder.withDetail("app",
                new HashMap<String, Object>() {{
                    put("name", "业务应用");
                    put("version", "1.0.0");
                    put("description", "整合 Actuator + SBA 可视化监控");
                    put("author", "ZENGYANYU");
                }}
        );
    }
}