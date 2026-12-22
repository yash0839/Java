package try_catc.Throw;

import java.util.Scanner;

public class ExceptionThrow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            System.out.println("enter the age");
            int age = sc.nextInt();
            if(age>=18){
                System.out.println("you can vote");
            }else{
                throw new ArithmeticException("min age is 18 required ");
            }
        
    }
}
