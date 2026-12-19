package emp;
public class emp_data {

    public static void main(String[] args) {

        // Create 20 Employee objects
        Employee[] employees = new Employee[20];

        employees[0] = new Employee(1, "Amit", 20000, "Pune", 9876543210L);
        employees[1] = new Employee(2, "Rahul", 35000, "Mumbai", 9876543211L);
        employees[2] = new Employee(3, "Yash", 60000, "Pune", 9876543212L);
        employees[3] = new Employee(4, "Akash", 45000, "Delhi", 9876543213L);
        employees[4] = new Employee(5, "Sagar", 75000, "Pune", 9876543214L);
        employees[5] = new Employee(6, "Rohit", 25000, "Nashik", 9876543215L);
        employees[6] = new Employee(7, "Karan", 80000, "Pune", 9876543216L);
        employees[7] = new Employee(8, "Vikas", 40000, "Mumbai", 9876543217L);
        employees[8] = new Employee(9, "Aman", 55000, "Pune", 9876543218L);
        employees[9] = new Employee(10, "Raj", 30000, "Delhi", 9876543219L);
        employees[10] = new Employee(11, "Neha", 90000, "Pune", 9876543220L);
        employees[11] = new Employee(12, "Pooja", 48000, "Mumbai", 9876543221L);
        employees[12] = new Employee(13, "Nikhil", 65000, "Pune", 9876543222L);
        employees[13] = new Employee(14, "Om", 22000, "Nashik", 9876543223L);
        employees[14] = new Employee(15, "Aarav", 72000, "Pune", 9876543224L);
        employees[15] = new Employee(16, "Ravi", 15000, "Delhi", 9876543225L);
        employees[16] = new Employee(17, "Kunal", 85000, "Pune", 9876543226L);
        employees[17] = new Employee(18, "Priya", 52000, "Mumbai", 9876543227L);
        employees[18] = new Employee(19, "Soham", 28000, "Pune", 9876543228L);
        employees[19] = new Employee(20, "Anil", 95000, "Delhi", 9876543229L);


        // Task 1: Count employees with salary below 50000

        int count = 0;

        for (int i = 0; i < employees.length; i++) {

            if (employees[i].getSalary() < 50000) {
                count++;
            }
        }

        System.out.println("Employees below 50000: " + count);


        // Task 2: Store employees with salary above 50000

        Employee[] highSalary = new Employee[employees.length];

        int index = 0;

        for (int i = 0; i < employees.length; i++) {

            if (employees[i].getSalary() > 50000) {
                highSalary[index] = employees[i];
                index++;
            }
        }

        System.out.println("\nEmployees with salary above 50000:");

        for (int i = 0; i < index; i++) {
            System.out.println(highSalary[i]);
        }


        // Task 3: Change Pune address to Mumbai

        for (int i = 0; i < employees.length; i++) {

            if (employees[i].getAddress().equals("Pune")) {
                employees[i].setAddress("Mumbai");
            }
        }

        System.out.println("\nUpdated Employee Details:");

        for (int i = 0; i < employees.length; i++) {
            System.out.println(employees[i]);
        }


        // find the higtest salary emp
        for( int i =0; i< employees.length; i++){
            if( employees[i].getSalary() > employees[0].getSalary()){
                employees[0]= employees[i];
            }
        }
        System.out.println("\nEmployee with highest salary:");
        System.out.println(employees[0]);
    }
}
