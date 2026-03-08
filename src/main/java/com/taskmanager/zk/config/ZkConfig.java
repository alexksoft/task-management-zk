package com.taskmanager.zk.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.zkoss.zk.au.http.DHtmlUpdateServlet;
import org.zkoss.zk.ui.http.DHtmlLayoutServlet;

import javax.servlet.Servlet;

@Configuration
public class ZkConfig {

    @Bean
    public ServletRegistrationBean<Servlet> zkLoader() {
        return new ServletRegistrationBean<>(new DHtmlLayoutServlet(), "*.zul");
    }

    @Bean
    public ServletRegistrationBean<Servlet> auEngine() {
        return new ServletRegistrationBean<>(new DHtmlUpdateServlet(), "/zkau/*");
    }
}
