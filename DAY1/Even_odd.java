package DAY1;
import java.util.Scanner;

public class Even_odd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an no:");
        int num = sc.nextInt();
        if (num%2==0)
            System.out.println("This is an even no");
        else
            System.out.println("Its an odd no");

        sc.close();
          
    }
    
}
