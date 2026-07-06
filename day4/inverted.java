package day4;

public class inverted {
    public static void main(String[] args){
        int n=5;
        for(int i=n;i<n;i++){
            for(int j=n;j>i;j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
