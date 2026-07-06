package oops.day11;
class A {
    private int bb;

    public int getA(int bb) {
        return bb;
    }

    public void setA(int bb) {
        if (bb > 0) {
            this.bb = bb;
        } else {
            System.out.println("Invalid input");
        }
    }
    public void display(){
        System.out.println(bb+" ");
    }
}
public class encapsulation{
    public static void main(String[] args){
        A a1=new A();
        a1.setA(2344);
        a1.display();
    }
}



