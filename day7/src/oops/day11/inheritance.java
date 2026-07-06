package oops.day11;
class node1{
    public void display(){
        System.out.println("hello");
    }
}
class node2 extends node1{
    public void displayinfo(){
        System.out.println("world");
    }
}
public class inheritance{
    public static void main(String[] args){
        node1 n1=new node1();
        node2 n2=new node2();
        n2.display();
        n2.displayinfo();
    }
}
