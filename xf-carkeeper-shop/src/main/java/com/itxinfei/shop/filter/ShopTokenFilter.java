//package com.itxinfei.shop.filter;
//
//import com.itxinfei.model.systeam.pojo.User;
//import com.itxinfei.utils.threadlocal.AdminThreadLocalUtils;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.core.annotation.Order;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.GenericFilterBean;
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.ServletRequest;
//import jakarta.servlet.ServletResponse;
//import jakarta.servlet.annotation.WebFilter;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
//@Slf4j
//@Component
//@WebFilter(filterName = "shopTokenFilter", urlPatterns = "/")
//@Order(1)
//public class ShopTokenFilter extends GenericFilterBean {
//
//    @Override
//    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
//        HttpServletRequest request = (HttpServletRequest) servletRequest;
//        HttpServletResponse response = (HttpServletResponse) servletResponse;
//        //从请求头中解析header中的数据
//        String userId = request.getHeader("userId");
//        if (!StringUtils.isBlank(userId)) {
//            User user = new User();
//            user.setId(Integer.valueOf(userId));
//            //设置到当前本地线程中
//            AdminThreadLocalUtils.setUser(user);
//        }
//        filterChain.doFilter(request, response);
//    }
//}
