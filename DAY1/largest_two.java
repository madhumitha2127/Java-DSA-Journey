package DAY1;
import java.util.Scanner;
public class largest_two {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first no:");
        int num_1=sc.nextInt();
        System.out.println("Enter the second no:");
        int num_2=sc.nextInt();
        if ( num_1>num_2)
            System.out.println("The first no is larger");
        else
            System.out.println("The second no is largest");
        sc.close();

    }
    
}
