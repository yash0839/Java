package try_catc.Throw;

public class UnderAgeException extends RuntimeException {
    private String message = "age should be at lest 18 to vote";

    UnderAgeException(){

    }

    @Override
    public String getMessage(){
        return  message;
    }
}
