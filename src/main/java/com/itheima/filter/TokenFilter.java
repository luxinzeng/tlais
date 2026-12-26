package com.itheima.filter;

import com.itheima.utils.JwtUtils;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
@Slf4j
//@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
        HttpServletResponse httpServletResponse = (HttpServletResponse) response;

        //获取请求的路径
        String requestURI = httpServletRequest.getRequestURI();
        //判断是否是登录请求，如果路径中包含“/login”，说明是登录操作，放行
        //contains是比较有无子串的
        if(requestURI.contains("/login")){
            log.info("登录请求，放行：{}",httpServletRequest);
            chain.doFilter(httpServletRequest,httpServletResponse);
            return;
        }
        //获取请求头token，，判断有没有请求头，有则放行,无则返回401
        String token = httpServletRequest.getHeader("token");

        if(token == null || token.isEmpty()){
            log.info("令牌未空");
            httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        //解析token，如果通过则放行，无则返回401
        try {
            JwtUtils.parseJwt(token);
        } catch (Exception e) {
            log.info("令牌非法");
            httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        log.info("令牌合法");
        chain.doFilter(httpServletRequest,httpServletResponse);
    }
}
