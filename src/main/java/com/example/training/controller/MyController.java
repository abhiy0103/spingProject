package com.example.training.controller;

import com.example.training.business.BusinessServiceLayer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MyController {
    @Autowired
    private BusinessServiceLayer businessServiceLayer;
    public long returnValueFromController()
    {

        return businessServiceLayer.calculateSum();
    }

}
