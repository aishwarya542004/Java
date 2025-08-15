public class subarrays {
    public static void main(String[] args) {

        int[] arr={2,4,6};

        for(int start=0;start<arr.length;start++){

            for(int end=start;end<arr.length;end++){

                for(int k=start;k<=end;k++){
                    System.out.println(arr[k] + " ");
                }
                System.out.println( );
            }
              
        }






        
    }
}
