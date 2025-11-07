package com.BeanAnnotation.Service;


import org.springframework.stereotype.Component;

public class FourWheeler implements BeanService {
    @Override
    public String getVehicle() {
        return "Four Wheeler!!";
    }
}
