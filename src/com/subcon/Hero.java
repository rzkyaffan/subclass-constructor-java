package com.subcon;

public class Hero{
    //Attribute
    String name;

    //Constructor
    Hero(String name){
        this.name = name;
    }

    void display(){
        System.out.println("Name: " + this.name);
    }
}
