package com.example.tution;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SubjectConfig {

    @Bean
    public SubjectJava getJava()
    {
        return new SubjectJava();
    }
    @Bean
    public SubjectPython getPython()
    {
        return new SubjectPython();
    }
    @Bean
    public SubjectSQL getSQL()
    {
        return new SubjectSQL();
    }


    @Bean
    public String data()
    {
        return "not possible....";
    }

    @Bean
    public Teacher takeAdmission()
    {
        return new Teacher(getSQL());//DI
    }
    }





