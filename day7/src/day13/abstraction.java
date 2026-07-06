package day13;
abstract class computer{
    abstract void display();
}
class laptop extends computer {
    void display() {
        System.out.println("laptop");
    }
}
class desktop extends computer{
    void display() {
        System.out.println("dekstop");
    }
}
public class abstraction {
    public static void main(String[]args){
        computer lap1=new laptop();
        computer desk1=new desktop();
        lap1.display();
        desk1.display();
    }
}
