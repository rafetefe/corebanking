package com.yuiteknoloji.rafetefe.teknikodev.corebanking.configurations;

import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.boot.reactor.netty.NettyReactiveWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MainConfiguration {

    @Bean
    public WebServerFactoryCustomizer<NettyReactiveWebServerFactory> pipelineDepthCustomizer() {
        return factory -> factory.addServerCustomizers(
                httpServer -> httpServer.maxPipelineDepth(128)
        );
    }

}
