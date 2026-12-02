package OOP.Encapsulation;

public class SamsungController {

    public static void main(String[] args) {

        Samsung s = new Samsung("S26", 78952);

        System.out.println(s.display());

        s.setModel("S26 Ultra");

        s.setPrice(98562);

        System.out.println(s.display());
    }
}