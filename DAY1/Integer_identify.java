package DAY1;

import java.util.Scanner;

public class Integer_identify{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an valid no:");
        int num =sc.nextInt();
        if (num >0)
           System.out.println("The no is positive:");
        else if (num ==0)
           System.out.println("This is Zero");
        else
           System.out.println("This is a negative no ");
        sc.close();

    }
    
}