//package com.itheima.filter;
//
//import jakarta.servlet.*;
//import jakarta.servlet.annotation.WebFilter;
//import lombok.extern.slf4j.Slf4j;
//
//import java.io.IOException;
//@WebFilter(urlPatterns = "/*")//拦截所有请求
//@Slf4j
//public class DemoFilter implements Filter {
//    //初始化，web服务器启动的时候,且只执行一次
//    @Override
//    public void init(FilterConfig filterConfig) throws ServletException {
////        Filter.super.init(filterConfig);
//        log.info("int初始化的方法运行了");
//    }
//
//    //拦截到请求后执行，且执行多次
//    @Override
//    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
//        log.info("doFilter的方法运行了");
//        //放行
//        chain.doFilter(request,response);
//    }
//
//    //销毁的方法，web服务器关闭的时候执行，且只执行一次
//    @Override
//    public void destroy() {
//        log.info("destory销毁的方法执行了");
////        Filter.super.destroy();
//    }
//}
