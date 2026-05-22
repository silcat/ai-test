package org.example.compare.config;

import org.example.compare.interceptor.UserSessionInterceptor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final UserSessionInterceptor userSessionInterceptor;

    public WebConfig(ObjectProvider<UserSessionInterceptor> userSessionInterceptor) {
        this.userSessionInterceptor = userSessionInterceptor.getIfAvailable();
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        if (userSessionInterceptor == null) {
            return;
        }
        registry.addInterceptor(userSessionInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/health");
    }
}
