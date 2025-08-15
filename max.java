public class max {
    public static void main(String[] args) {
        int[] arr={5,40,15,25,50};
        int max=arr[0];
        for(int i =1;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
               
            }

        }
         System.out.println("The Maximum number is " + max);
    }
}
