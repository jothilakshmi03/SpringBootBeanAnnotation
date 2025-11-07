package com.BeanAnnotation.Controller;

import com.BeanAnnotation.Service.BeanService;
import org.springframework.stereotype.Component;


public class BeanController {
    private BeanService beanService;

    //constructor injection
    public BeanController(BeanService beanService) {
        this.beanService = beanService;
    }

    public String getController(){
        return beanService.getVehicle();
    }
}
