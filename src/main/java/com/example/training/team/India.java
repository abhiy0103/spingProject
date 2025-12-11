package com.example.training.team;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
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
