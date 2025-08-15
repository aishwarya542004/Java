public class samevalue {
    public static void main(String[] args) {
        
        int[] array={1,2,3,4};

        boolean duplicate = false;

        for(int i =0; i<array.length;i++){
            for(int j = i+1; j <array.length;j++){
                if(array[i]==array[j]){
                    System.out.println("True the value is repeated");

                    duplicate=true;
                    break;

                   
                }
                
            }

            if(duplicate){
                break;
            }

            
                
        }

        if(!duplicate){
            System.out.println("no value is duplicate");
        }
    }
}
