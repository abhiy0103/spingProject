package com.example.training.team;

import org.springframework.stereotype.Component;

@Component
public class Bangladesh  implements CountryConsole{

    public void capital()
    {
        System.out.println(" Dhaka is capital");
    }
    public void currency()
    {
        System.out.println(" Taka is currency");
    }
}
