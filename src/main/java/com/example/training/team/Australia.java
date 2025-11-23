package com.example.training.team;

import org.springframework.stereotype.Component;

//@Component
public class Australia  implements CountryConsole{

    public void capital()
    {
        System.out.println(" Canberra is capital");
    }
    public void currency()
    {
        System.out.println(" AUD is currency");
    }
}
