package day14;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class list {
    public static void main (String[] args) {
        List<String> list = new ArrayList<>();
        list.add("apple");
        list.add("orange");
        list.add("pineapple");
        list.remove(2);
        list.addFirst("orange");
        List<String> name = Arrays.asList("mmm", "nnn");
        list.addAll(name);
        System.out.println(list);
    }
}
