package com.yuiteknoloji.rafetefe.teknikodev.corebanking.config;

import org.springframework.boot.reactor.netty.NettyReactiveWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfiguration {

    @Bean
    public WebServerFactoryCustomizer<NettyReactiveWebServerFactory> pipelineDepthCustomizer() {
        return factory -> factory.addServerCustomizers(
                httpServer -> httpServer.maxPipelineDepth(128)
        );
    }
}
