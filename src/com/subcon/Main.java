package com.subcon;

//Subclass
class HeroStrength extends Hero{

    //Constructor
    HeroStrength(String name, double deffencePower){
        super(name,deffencePower);
    }

    //Overloading 
    HeroStrength(String name){
        super(name);
    }
}

public class Main {
    public static void main(String[] args){
        Hero hero1 = new Hero("Maman Suherman", 10); //Ini make constructor superclass
        hero1.display();

        HeroStrength hero2 = new HeroStrength("Kucup"); //Ini make heroStrength
        hero2.display();

        HeroStrength hero3 = new HeroStrength("Otong");
        hero3.display();
    }
}
