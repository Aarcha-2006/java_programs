

public class vowel {
    public static void main(String[] args) {
        int count = 0;
        String name="hello world";
        String str=name.toLowerCase();
        char[] arr=name.toCharArray();
        for (char num :arr)
        {
            if (num == 'a' || num == 'e' || num == 'i' || num == 'o' || num == 'u') {
                count++;
            }
        }
        System.out.print("no.of vowels:"+count);
    }
}
