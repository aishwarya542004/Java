public class BinnarySrearch {

    static void abc(int arr[],int l,int r,int t){

            while(l<=r){
                int m = l + (r - l) / 2; 

                if(arr[m]==t){
                    System.out.println("elemnt found at index"+m);
                    return;
                }
                if(arr[m]<t){
                    l=m+1;
                }
                else{
                    r=m-1;
                }
            }
            System.out.println("Element not found");
        }
    public static void main(String[] args) {
     
        int[] arr={5,10,15,20,25,30,35,40,45,50};
        int t = 35;
        abc(arr,0,arr.length-1,t);
}

}


