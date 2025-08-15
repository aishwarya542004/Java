import java.util.*;
public class input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] marks = new int[100];
        
         marks[0] = sc.nextInt();
         marks[1]=sc.nextInt();
         marks[2]=sc.nextInt();

         System.out.println("Marks of Physics " + marks[0]);
         System.out.println("Marks of Chemistry " + marks[1]);
         System.out.println("Marks of Maths " + marks[2]);


    }
}
