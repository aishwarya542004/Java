public class kadanes {
    public static void main(String[] args) {
        
        int[] array = {-2,3,-1,4,-5,8};
        int maxsum= array[0];
        int currentsum = 0;

        for(int i =0;i<array.length;i++){

            currentsum = currentsum+array[i];

            if(currentsum>maxsum){

                maxsum=currentsum;

            }

            if(currentsum<0){
                currentsum=0;
            }

        }

        System.out.println("maximum sum is" +  " " + maxsum);
    }
}