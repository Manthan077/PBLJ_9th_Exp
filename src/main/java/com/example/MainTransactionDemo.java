package com.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.config.AppConfig;
import com.example.service.StudentService;

public class MainTransactionDemo {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        StudentService ss = ctx.getBean(StudentService.class);
        try {
            ss.transactionalDemo();
        } catch (Exception e) {
            System.out.println("Transaction rolled back: " + e.getMessage());
        }
        System.out.println("Students after rollback: " + ss.allStudents());
        ctx.close();
    }
}
