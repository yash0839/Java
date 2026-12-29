package Collection.List;
// import java.util.*;

public class Employee {


    private String name;
    private double salary;
    private String address;


    public Employee() {
    	super();
    }

    // Parameterized constructor
    public Employee( String name, double salary,
                    String address) {

        this.name = name;
        this.salary = salary;
        this.address = address;

    }

    // Getters and Setters
   

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

   



    
    @Override
    public String toString() {
        return "Employee [name=" + name +
                ", salary=" + salary +
                ", address=" + address +
                "]";
    }
}
