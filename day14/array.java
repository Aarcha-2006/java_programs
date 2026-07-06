package day14;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class array{
    public static void main(String[] args){
        List<String> list=new ArrayList<>(Arrays.asList("A","B","C"));
        list.set(1,"b");
        list.add(2,"B");
        list.replaceAll(s->s.toLowerCase());
        list.replaceAll(s->s.toUpperCase());
        Collections.reverse(list);
        Collections.sort(list);
        Collections.shuffle(list);
        System.out.println(list);
    }
}
