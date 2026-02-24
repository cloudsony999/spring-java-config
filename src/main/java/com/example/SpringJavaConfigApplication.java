package com.example;

import com.example.tution.Teacher;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringJavaConfigApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SpringJavaConfigApplication.class, args);
        TravelAgent tr= (TravelAgent)context.getBean(TravelAgent.class);
        tr.startJourney();

        IO.println("----------------------------");

        Teacher tc=(Teacher)context.getBean("takeAdmission");
        tc.startClass();

    }

}
