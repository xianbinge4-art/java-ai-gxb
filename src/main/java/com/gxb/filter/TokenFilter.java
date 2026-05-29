/*
package com.gxb.filter;

import com.gxb.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
@WebFilter(urlPatterns = "/**")
public class TokenFilter  implements Filter {


    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        */
/*1:获取请求路径*//*

        String requestURI = request.getRequestURI();// /login /user/info

        */
/*2. 判断是否是登录请求,如果路径包含/login,那么就是登录操作,直接放行.*//*

        if (requestURI.contains("/login")) {
            log.info("登录请求,直接放行");
            filterChain.doFilter(request, response);
            return;
        }


        //3.获取请求头里面的token
        String token = request.getHeader("token");


        //4.判断token是否存在,如果不存在,说明没有登录,直接返回错误信息.
        if (token == null|| token.isEmpty()) {
            log.info("没有登录,直接返回错误信息");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        //5.如果存在,验证token是否合法,如果不合法,说明登录过期,直接返回错误信息.
        try {
            Claims claims = JwtUtils.parseJwt(token);
        } catch (Exception e) {
            log.error("token解析失败",e);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }



        //6.校验通过,放行
   log.info("令牌合法,放行");
        filterChain.doFilter(request, response);

    }
}

*/
