package try_catc.Throw;

public class MainFinally {
    public static void main(String[] args) {
        System.out.println("my class");
        String str = null;
        try{
            System.out.println(10/0);
            System.out.println(str.length());
        }catch(NullPointerException e){
            System.out.println("null used as referces");
        }catch(ArithmeticException e){
            System.out.println("con't divisible by 0");
        }
        finally{
            System.out.println("hello guys");
        }
    }
    
}
