package DAY1;
import java.util.Scanner;
public class largest_three {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first no:");
        int num_1 = sc.nextInt();
        System.out.print("Enter the second no:");
        int  num_2 = sc.nextInt();
        System.out.print("Enter the third no:");
        int  num_3 = sc.nextInt();
        if(num_1>num_2 & num_1>num_3)
            System.out.println("The largest no is first no");
        if(num_2>num_1 & num_2>num_3)
            System.out.println("The largest no is second no");
        else
            System.out.println("The largest no is third no");
        sc.close();

    }
}
