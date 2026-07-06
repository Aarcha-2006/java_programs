package day8;

public class palindrome {
    public static void main(String[] args) {
        String name = "hello world";
        System.out.println(Palindrom(name));
    }
    public static boolean Palindrom(String name){
        int start=0;
        int end=name.length()-1;
        while(start<end)
        {
            if(name.charAt(start)!=name.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}






