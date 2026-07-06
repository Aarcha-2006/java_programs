package day12;

import day8.string;

class Animal{
    void sound(){
        System.out.println(" making sound");
        }
    void sleep(){
        System.out.println(" sleeping" );
    }
}
class dog extends Animal{
    String name;
    dog(String name)
    {
        this.name=name;
    }
    void bark (){
        System.out.println(name +" bark");
    }
    void sleep(){
        System.out.println(name +" sleeping");
    }
}
class cat extends Animal{
    String name;
    cat(String name){
        this.name=name;
    }
    void  meow(){
        System.out.println(name+" meow");
    }
    void sleep(){
        System.out.println(name+"sleeping");

    }
}
public class method{
    public static void main(String[] args){
        dog d=new dog("bruno");
        cat c=new cat("kituu");
        d.sound();
        c.sound();
        c.sleep();
        d.sleep();
}    }
