package com.BeanAnnotation.config;

import com.BeanAnnotation.Controller.BeanController;
import com.BeanAnnotation.Service.FourWheeler;
import com.BeanAnnotation.Service.TwoWheeler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public FourWheeler fourWheeler(){
        return new FourWheeler();
    }
    @Bean
    public TwoWheeler twoWheeler(){
        return new TwoWheeler();
    }
    @Bean
    public BeanController beanController(){
        return new BeanController(twoWheeler());
    }
}
