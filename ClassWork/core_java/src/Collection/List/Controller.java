package Collection.List;

import java.util.ArrayList;
import java.util.List;

public class Controller {
    public static void main(String[] args) {
        

    List list = new ArrayList();

    Student s1 = new Student("abc",75.0, 987456321);
    Student s2 = new Student("efg",55.32, 654789321);
    Student s3 = new Student("lmn",95.32, 852369714);

    Employee e1 = new Employee("xyz", 50000.0,"pune");
    Employee e2 = new Employee("pqr", 60000.0, "mumbai");
    Employee e3 = new Employee("uvw", 70000.0, "pune");
    
    list.add(s1);
    list.add(s2);
    list.add(s3);
    list.add(e1);
    list.add(e2);
    list.add(e3);

    

        for(Object o : list){
            if(o instanceof Student){
                Student s = (Student) o;
                if(s.getMarks() > 70){
                    System.out.println(s.getName() + " " + s.getMarks()+ " ");
                }
            }
        // }

        // for(Object o : list){
            if(o instanceof Employee){
                Employee e = (Employee) o;
                if(e.getSalary() < 5000){
                    System.out.println(e.getName()+ " "+ e.getSalary()+" ");
                }
            }
        }
    }
}

