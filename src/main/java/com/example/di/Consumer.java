package com.example.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Consumer {
    @Autowired
    private MessageService messageService;
    public void showMessage() {
        System.out.println(messageService.getMessage());
    }
}
