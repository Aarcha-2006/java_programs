package day5;

public class maxmin {
    public static void main(String[]args)
    {
        int[]arr=new int[]{4,8,9,1,10};
        int max=arr[0];
        int min=arr[0];
        for(int i=0;i<5;i++)
        {
            while(arr[i]>max)
            {
                max=arr[i];
            }
            while(arr[i]<min)
            {
                min=arr[i];
            }

        }
        System.out.println(max);
        System.out.println(min);


    }
}
