package try_catc.Throw;

public class EceptionAge {
    public static void main(String[] args) {
        int age = 15;
        try{
        if(age >= 18){
            System.err.println("you can vote");
        }else{
            throw new UnderAgeException();
        }
    }catch(UnderAgeException e){
        System.out.println(e.getMessage());
    }
    }
    
}
