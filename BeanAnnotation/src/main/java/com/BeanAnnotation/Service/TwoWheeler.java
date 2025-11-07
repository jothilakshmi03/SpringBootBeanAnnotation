package com.BeanAnnotation.Service;

import org.springframework.stereotype.Component;


public class TwoWheeler implements BeanService{
    @Override
    public String getVehicle() {
        return "Two Wheeler!!";
    }
}
