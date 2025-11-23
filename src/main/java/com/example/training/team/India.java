package com.example.training.team;

import org.springframework.stereotype.Component;

//@Component
public class India implements CountryConsole{

    public void capital()
    {
        System.out.println(" Delhi is capital");
    }
    public void currency()
    {
        System.out.println(" Rupee is currency");
    }
}
