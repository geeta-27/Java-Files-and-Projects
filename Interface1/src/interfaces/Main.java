package interfaces;

public class Main {
	public static void main(String[] args) {
		Rabbit R=new Rabbit();
		Cheetha C=new Cheetha();
		Fish F=new Fish();
		R.flee();
		C.hunt();
		C.flee();
		F.flee();
		F.hunt();
	}

}
