package student;

public class stud_data {
    public static void main (String[] args) {

        // Create 20 Student objects
        Student[] students = new Student[20];

        students[0] = new Student(1, "Amit", 85.5, "Pune");
        students[1] = new Student(2, "Rahul", 92.0, "Mumbai");
        students[2] = new Student(3, "Yash", 78.5, "Pune");
        students[3] = new Student(4, "Akash", 88.0, "Delhi");
        students[4] = new Student(5, "Sagar", 95.5, "Pune");
        students[5] = new Student(6, "Rohit", 82.0, "Nashik");
        students[6] = new Student(7, "Karan", 90.5, "Pune");
        students[7] = new Student(8, "Vikas", 87.0, "Mumbai");
        students[8] = new Student(9, "Aman", 91.5, "Pune");
        students[9] = new Student(10, "Raj", 79.0, "Delhi");
        students[10] = new Student(11, "Neha", 94.5, "Pune");
        students[11] = new Student(12, "Pooja", 89.0, "Mumbai");
        students[12] = new Student(13, "Nikhil", 93.5, "Pune");
        students[13] = new Student(14, "Om", 81.0, "Nashik");
        students[14] = new Student(15, "Aarav", 96.5, "Pune");
        students[15] = new Student(16, "Ravi", 77.0, "Delhi");
        students[16] = new Student(17, "Kunal", 92.5, "Pune");
        students[17] = new Student(18, "Priya", 88.0, "Mumbai");
        students[18] = new Student(19, "Soham", 80.5, "Pune");
        students[19] = new Student(20, "Anil", 97.0, "Delhi");

// count studants with marks below 80
    int ct=0;

    for(int i =0; i < students.length; i++){
        if(students[i].getMarks()<80){
            ct++;
        }
    } 
    System.out.println("Students with marks below 80: " + ct);
    

    // store students with marks above 75 in anouther array

    Student[] newstud = new Student[20];
    int index = 0;
    for( int i=0; i< students.length; i++){
        if(students[i].getMarks()>75){
            newstud[index]= students[i];
            index++;
        }
    }
    System.out.println("Students with marks above 75:");
     for( int i =0; i<index; i++){
        System.out.println(newstud[i]);
     }


    // change the city pune to mumbai

     for( int i=0; i< students.length; i++){
        if(students[i].getCity().equals("Pune")){
            students[i].setCity("Mumbai");
        }
     }
     System.out.println("update students details:");
     for( int i =0; i< students.length;i++){
        System.out.println(students[i]);
     }

}
    
}
