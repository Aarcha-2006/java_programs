package day14;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class arraylist {
    public static void main(String[] args){
        List<String>list=new ArrayList<>(Arrays.asList("A","B","C"));
                String n=list.get(0);
                System.out.println(n);
                  int n2=list.indexOf("A");
                System.out.println(n2);
                int n1=list.lastIndexOf("A");
                System.out.println(n1);
    }
}
