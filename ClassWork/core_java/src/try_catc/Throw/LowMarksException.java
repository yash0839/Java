package try_catc.Throw;

public class LowMarksException extends Exception {
    private String message;
    public LowMarksException(String message){
        this.message = message;
    }

    @Override
    public String getMessage(){
        return message;
    }
    
}
