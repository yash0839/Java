package try_catc.Throw;

public class MarksDemo {
    public static void main(String[] args) throws LowMarksException{
        int marks = 30;
        try{
        if(marks >= 35){
            System.out.println("you are passed");
        }else{
             throw new LowMarksException("min marks for passing is 35");
        }
    }catch(LowMarksException e){
        System.out.println(e.getMessage());
    }
    }
    
}
