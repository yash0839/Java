package polymorphism;

public class ContructerOverloading {

    int id;
    String name;
    double marks;

   
    ContructerOverloading() {
       super();
    }

    
    ContructerOverloading(int id) {
        this.id = id;
    }

    ContructerOverloading(int id, String name) {
        this.id = id;
        this.name = name;
    }

    ContructerOverloading(int id, String name, double marks) {
        this.id = id;
        this.name= name;
        this.marks=marks;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("----------------");
    }

    public static void main(String[] args) {

        ContructerOverloading s1 = new ContructerOverloading();
        ContructerOverloading s2 = new ContructerOverloading(101);
        ContructerOverloading s3 = new ContructerOverloading(102, "Yash");
        ContructerOverloading s4 = new ContructerOverloading(103, "Rahul", 85.5);

        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}