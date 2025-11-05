package com.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.config.AppConfig;
import com.example.di.Consumer;

public class MainDI {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        Consumer consumer = ctx.getBean(Consumer.class);
        consumer.showMessage();
        ctx.close();
    }
}
