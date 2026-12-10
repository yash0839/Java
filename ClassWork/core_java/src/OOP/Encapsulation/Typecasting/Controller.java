package OOP.Encapsulation.Typecasting;

public class Controller {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child c = new Child();
		c.demo();
		c.hello();
		
		Parent p = new Child();  // upcasting
		Child c1 = (Child) p;  // doencasting
	}

}
