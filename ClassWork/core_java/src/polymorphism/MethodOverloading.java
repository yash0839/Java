package polymorphism;

public class MethodOverloading {

    void add(int a, int b) {
        System.out.println(a + b);
    }

    void add(int a, int b, int c) {
        System.out.println(a + b + c);
    }



public class Main {
    public static void main(String[] args) {

        MethodOverloading m = new MethodOverloading();

        m.add(10, 20);
        m.add(10, 20, 30);
    }
}

}
