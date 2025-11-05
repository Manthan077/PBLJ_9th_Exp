package com.example.di;

import org.springframework.stereotype.Service;

@Service
public class MessageServiceImpl implements MessageService {
    public String getMessage() {
        return "Hello from MessageService";
    }
}
