package com.example.training.controller;

import com.example.training.configurations.CurrencyConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CurrencyController {
    @Autowired
    private CurrencyConfig currencyConfig;
    @RequestMapping("/currency-config")
    public CurrencyConfig currencyConfigMethod()
    {
        return currencyConfig;
    }
}
