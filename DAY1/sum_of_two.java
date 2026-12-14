package DAY1;
import java.util.Scanner;

public class sum_of_two{
    public static void  main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first no:");
        int num_1 =sc.nextInt();
        System.out.print("Enter the second no:");
        int num_2 = sc.nextInt();
        int sum = num_1+num_2;
        System.out.print("The sum of two numbers are :"+sum);
        sc.close();
    }
}