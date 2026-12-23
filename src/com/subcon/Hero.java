package com.subcon;

public class Hero{
    //Attribute
    String name;
    double deffencePower;

    //Constructor
    Hero(String name, double deffencePower){
        this.name = name;
        this.deffencePower = deffencePower;
    }
    //Overloading constructor
    Hero(String name){
        this.name = name;
    }

    //method
    void display(){
        System.out.println("Name: " + this.name);
        System.out.println("Deffence Power: "+this.deffencePower);
    }
}
