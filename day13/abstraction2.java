package day13;
abstract class computer1{
    void display(){
        System.out.println("hello world");
    }
}
abstract class laptop2 extends computer1 {
    void display() {
        super.display();
        System.out.println("Laptop");
    }
}
class vivo extends laptop2 {
}
class model extends laptop2{
}
class dekstop extends computer1{
    void display(){
        System.out.println("dekstop");
    }
}
public class abstraction2 {
    public static void main(String[] args){
        computer1 v=new vivo();
        computer1 m=new model();
        v.display();
        m.display();
    }
}
