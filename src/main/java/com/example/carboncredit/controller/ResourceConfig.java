package com.example.carboncredit.controller;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableWebMvc
public class ResourceConfig implements WebMvcConfigurer {

    // กำหนด path สำหรับการเข้าถึงไฟล์ใน uploads
    private static final String[] CLASSPATH_RESOURCE_LOCATIONS = {
            "classpath:/uploads/",  // เปลี่ยนเป็น "classpath:/uploads/"
            "classpath:/static/",
            "classpath:/public/"
    };

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // สำหรับการเข้าถึง WebJars
        if (!registry.hasMappingForPattern("/webjars/**")) {
            registry.addResourceHandler("/webjars/**")
                    .addResourceLocations("classpath:/META-INF/resources/webjars/");
        }

        // สำหรับการเข้าถึงไฟล์ในโฟลเดอร์ uploads
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(CLASSPATH_RESOURCE_LOCATIONS);
    }
}
