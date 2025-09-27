package method;

public class Cat extends Animal {
	
	String name2;
	int age;
	
	Cat(String name, String classes, int year,String name2, int age) {
		super(name, classes, year);
		this.name2=name2;
		this.age=age;
	}
	public String toString() {
		return super.toString()+"\n"+name2+"\n"+age;
	}

	@Override
	void speak()
	{
		System.out.println("This is going meow meow");
	}
}
