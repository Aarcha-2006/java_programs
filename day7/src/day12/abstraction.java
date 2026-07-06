package day12;
abstract class Ann{
    abstract void run();
    abstract void display();
    void display2(){
        System.out.println("heee");
    }
}
class Bn extends Ann{
    void run(){
        System.out.println("helo world");
    }
    void display(){
        System.out.println("hello world");
    }
}
public class abstraction{
    public static void main(String[] args){
        Bn b=new Bn();
        b.display();
        b.run();
    }
}
