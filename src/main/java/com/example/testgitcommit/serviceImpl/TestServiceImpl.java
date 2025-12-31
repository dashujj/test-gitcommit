package com.example.testgitcommit.serviceImpl;


import com.example.testgitcommit.service.TestService;
import org.springframework.stereotype.Service;

@Service
public class TestServiceImpl implements TestService {
    @Override
    public void method() {
        System.out.println(TestServiceImpl.class);
    }
}
