package com.itheima.interceptor;

import com.itheima.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 令牌校验的拦截器
 */
@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {


        //获取请求的路径
        String requestURI = request.getRequestURI();
        //判断是否是登录请求，如果路径中包含“/login”，说明是登录操作，放行
        //contains是比较有无子串的
        if(requestURI.contains("/login")){
            log.info("登录请求，放行：{}",request);
            return true;
        }
        //获取请求头token，，判断有没有请求头，有则放行,无则返回401
        String token = request.getHeader("token");

        if(token == null || token.isEmpty()){
            log.info("令牌未空");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        //解析token，如果通过则放行，无则返回401
        try {
            JwtUtils.parseJwt(token);
        } catch (Exception e) {
            log.info("令牌非法");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        log.info("令牌合法");
        return true;
    }
}
