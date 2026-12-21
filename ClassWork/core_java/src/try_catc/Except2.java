package try_catc;

public abstract class Except2 {
    public static void main(String[] args) {
        int arr[]= {1,2,3,4,5};
        String str = null;
        
        try{
           System.out.println(arr[10]);
           System.out.println(str.length());
            System.out.println(10/0);
        }catch(Exception e){
            System.out.println("exception handle");
        }catch(NullPointerException e){
            System.out.println("null used as refernce");
        }catch(ArithmeticException e){
            System.out.println("don't divited by 0");
        }
    }
    
}

