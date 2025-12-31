package com.example.testgitcommit.serviceImpl;


import com.example.testgitcommit.service.TestService;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Service;

@Service
public class TestServiceImpl implements TestService, BeanPostProcessor {

    private String name;

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        name=beanName;
        System.out.println("我的bean:"+beanName);
        return BeanPostProcessor.super.postProcessBeforeInitialization(bean, beanName);
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        return BeanPostProcessor.super.postProcessAfterInitialization(bean, beanName);
    }

    @Override
    public void method() {
        System.out.println(TestServiceImpl.class);

    }
}
