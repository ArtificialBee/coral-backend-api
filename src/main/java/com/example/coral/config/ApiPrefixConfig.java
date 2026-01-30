package com.example.coral.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ApiPrefixConfig implements WebMvcConfigurer {

    @Override
    public void configurePathMatch(PathMatchConfigurer configurer) {
        configurer.addPathPrefix(
                "/api/v1",
                clazz -> clazz.getPackageName().contains(".controllers.api")
        );

        configurer.addPathPrefix(
                "/admin",
                clazz -> clazz.getPackageName().contains(".controllers.admin")
        );
    }
}
