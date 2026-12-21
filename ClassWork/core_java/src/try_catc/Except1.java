package try_catc;

public class Except1 {
    public static void main(String[] args){
     try{
        System.out.println(10/0);
     }
    
        catch(ArithmeticException e){
            System.out.println("don't divited by 0");
        }
    
    }
}