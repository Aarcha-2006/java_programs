public class longest {
    public static void main(String[] args)
    {
        String str="The is the Longest String";
        String[] arr=str.split(" ");
        String longest=arr[0];
        for(int i=1;i<arr.length-1;i++){
            if(arr[i].length()>longest.length()){
                longest=arr[i];
            }
        }
       System.out.println(longest);
    }
}
