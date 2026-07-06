package day13;
class A{
    void display(){
        System.out.println("hello world");
    }
}
class B extends A{
    void display(){
        super.display();
        System.out.println("hlo aarcha");
    }
}
public class keyword{
    public static void main(String[] args) {
        B b = new B();
        b.display();
    }
}


