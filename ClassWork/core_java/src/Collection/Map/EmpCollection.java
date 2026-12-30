package Collection.Map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class EmpCollection {
    public static void main(String[] args) {
        Employee e1 = new Employee("abcd", 50000);
        Employee e2 = new Employee("efgh", 60000);
        Employee e3 = new Employee("ijkl", 70000);
        Employee e4 = new Employee("mnopq", 40000);

        Map<Integer, Employee> employee = new HashMap<Integer, Employee>();

        employee.put(1, e1);
        employee.put(2, e2);
        employee.put(3, e3);
        employee.put(4, e4);

        System.out.println(employee);


        Collection<Employee> emps = employee.values();

        for(Employee e : emps){
            if(e.getSalary()>50000){
                System.out.println(e);
            }
        }
    }
    
}
