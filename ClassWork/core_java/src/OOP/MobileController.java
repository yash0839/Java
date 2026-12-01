package OOP;

public class MobileController {

    public static void main(String[] args) {

        Mobile mobile = new Mobile();

        System.out.println(mobile);

        mobile.gaming();

        System.out.println(mobile.brand);
        System.out.println(mobile.model);
        System.out.println(mobile.ram);
        System.out.println(mobile.storage);

        System.out.println("=============================================");

        Mobile mobile2 = new Mobile();

        System.out.println(mobile2);

        mobile2.brand = "Samsung";
        mobile2.model = "S26";
        mobile2.ram = 16;
        mobile2.storage = 256;

        System.out.println(mobile2.brand);
        System.out.println(mobile2.model);
        System.out.println(mobile2.ram);
        System.out.println(mobile2.storage);
    }
}