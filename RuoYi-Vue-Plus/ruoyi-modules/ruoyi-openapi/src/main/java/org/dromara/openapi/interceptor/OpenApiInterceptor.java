package org.dromara.openapi.interceptor;

import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.sign.template.SaSignUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * OpenAPI 专用签名拦截器
 * 用于完全接管被全局登录放行（在 application.yml 配置 exclude）后的接口验签
 */
@Configuration
public class OpenApiInterceptor implements WebMvcConfigurer, HandlerInterceptor {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 专门拦截 /openapi/** 路由
        registry.addInterceptor(this).addPathPatterns("/openapi/**");
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 在这里显式调用 Sa-Token 的签名校验算法
        // 外部企业必须提供 timestamp, nonce, sign 参数，缺一不可！
        SaSignUtil.checkRequest(SaHolder.getRequest());
        
        // 校验通过，放行请求
        return true;
    }
}
