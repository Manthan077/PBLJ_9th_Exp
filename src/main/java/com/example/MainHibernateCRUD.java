package com.example;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.config.AppConfig;
import com.example.entity.Student;
import com.example.service.StudentService;

public class MainHibernateCRUD {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        StudentService ss = ctx.getBean(StudentService.class);
        Student s1 = new Student("John", 19, "A");
        Student s2 = new Student("Emma", 20, "B");
        Integer id1 = ss.createStudent(s1);
        Integer id2 = ss.createStudent(s2);
        List<Student> list1 = ss.allStudents();
        System.out.println("After insert: " + list1);
        Student fetched = ss.findStudent(id1);
        System.out.println("Fetched: " + fetched);
        fetched.setGrade("A+");
        ss.modifyStudent(fetched);
        System.out.println("After update: " + ss.findStudent(id1));
        ss.removeStudent(id2);
        System.out.println("After delete: " + ss.allStudents());
        ctx.close();
    }
}
