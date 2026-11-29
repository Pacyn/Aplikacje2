package com.example.spring;

public class Person {

    private String firstName;
    private String familyName;

    public Person(String firstName, String familyName){
        this.firstName = firstName;
        this.familyName = familyName;
    }

    public Person(){}

    public String getFirstName(){
        return firstName;
    }

    public String getFamilyName(){
        return familyName;
    }

    public void setFirstName(String value){
        firstName = value;
    }

    public void setFamilyName(String value){
        familyName = value;
    }
}
