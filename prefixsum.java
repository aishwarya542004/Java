public class prefixsum {
    public static void main(String[] args) {
        int[] array={2,4,6,8};

        int[] prefix = new int[array.length];

        prefix[0]=array[0];

        for(int i=1;i<array.length;i++){

            prefix[i]=prefix[i-1]+array[i];
        }

        for(int i=0;i<prefix.length;i++){
            System.out.println(" " + prefix[i]);
        }
    }
}
