package try_catc;
import java.util.Scanner;

public class ArithExcep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the 1st number : ");
        int num1 = sc.nextInt();
        
        System.out.println("enter the 2nd no : ");
        int num2 = sc.nextInt();

        try{
            int result = num1/num2;
            System.out.println("division result: " + result);
        }catch(ArithmeticException e){
            System.out.println("error: connot divide a no by 0.");
        }

        sc.close();
    }
}
