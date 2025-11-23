package com.example.training.team;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Runner {
    @Autowired
    private CountryConsole console;

    public Runner(CountryConsole console)
    {
        this.console=console;
    }
    public void run()
    {
        console.capital();
        console.currency();
    }
}
