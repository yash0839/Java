package Collection.List;
// import java.util.*;


public class Student {

    private String name;
    private double marks;
    private int stdnumber;

    public Student(){
        super();
    }

    public Student (  String name, double marks, int stdnumber){
        this.name = name;
        this.marks = marks; 
        this.stdnumber= stdnumber;
    }


    
    public String getName(){
        return name;
    }   
    public void setName( String name){
        this.name = name;
    }

    public double getMarks(){
        return marks;
    }
    public void setMarks(double marks){
        this.marks = marks;
    }

    public Integer getNumber(){
        return stdnumber;
    }
    public void setNumber(Integer number){
        this.stdnumber= stdnumber;
    }


    @Override
    public String toString(){
        return "Name: " + name + ", Marks: " + marks + ", Number: " + stdnumber;

    }
}

