package day12;
 class A {
     A() {
         System.out.println("A");
     }

     A(int a) {
         System.out.println("A is b");
     }
 }

 class b extends A {
     b(){
         System.out.println("B");
     }


     b(int a){

         System.out.println("B is A");
     }
}
public class superjava {
     public static void main(String[] args) {
         b b =new b(5);
     }
}
