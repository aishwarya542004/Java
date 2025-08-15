public class subarraysum {

    public static void main(String[] args) {
        
        int[] arr={-2,1,-3,4,-1,2,1,-5,4};

        int maxarray=Integer.MIN_VALUE;

        for(int start=0;start<arr.length;start++){
            for(int end=start;end<arr.length;end++){
                int sum = 0;
                for(int k = start; k<=end;k++){
                    sum = sum+arr[k];
                }

                if(sum>maxarray){

                    maxarray=sum;

                }
            }
        }
        System.out.println("maximum sum of array is " + maxarray);
    }
}