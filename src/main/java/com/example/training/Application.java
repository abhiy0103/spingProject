package com.example.training;

import com.example.training.controller.MyController;
import com.example.training.team.Runner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.example")
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context= SpringApplication.run(Application.class, args);
        Runner country= context.getBean(Runner.class);
           country.run();
        MyController controller= context.getBean(MyController.class);
        System.out.println("My controller operation value is = "+controller.returnValueFromController());
	}

}
