package method;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal a=new Animal(null, null, 0);
		a.speak();
		Dog d=new Dog("Animal", "Animalia", 20, "Jonny", "Doging");
		d.speak();
		Cat c=new Cat("Animal", "Animalia", 18, "Fishy", 78);
		c.speak();
		
		System.out.println();
		System.out.println(d.toString());
		System.out.println();
		System.out.println(c.toString());

	}

}
