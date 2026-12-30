package Collection.Set;

public class Setemp {

    private String empName;
    private double salary;

    // Constructor
    public Setemp(String empName, double salary) {
        this.empName = empName;
        this.salary = salary;
    }

    // Getter
    public String getEmpName() {
        return empName;
    }

    public double getSalary() {
        return salary;
    }

    // Setter
    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // HashCode
    @Override
    public int hashCode() {
        return empName.hashCode() + Double.hashCode(salary);
    }

    // toString
    @Override
    public String toString() {
        return "Employee Name: " + empName +
               ", Salary: " + salary;
    }
}
