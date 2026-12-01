package OOP;

public class Car {

	String name;
	double price;
	String colou;
	
	Car(String name, double price, String colou){
		this.name = name;
		this.price= price;
		this.colou= colou;
	}
	
	public void display() {
		System.out.println("name: "+name);
		System.out.println("price: "+price);
		System.out.println("colou: "+colou);
	}
	

}
