package com.example.tution;

public class Teacher {


    private PL pl;

    private String value;

    public Teacher(PL pl) {
        this.pl = pl;
    }

    public Teacher(String value) {
        this.value = value;
    }

    public void startClass()
    {
        this.pl.syntax();
    }
}
