package dynamic;
import java.util.*;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Animal animal;
		
		System.out.println("What animal do you want?");
		System.out.println("(1=dog) or (2=cat):");
		int choice=sc.nextInt();
		if(choice==1)
		{
			animal=new Dog();
			animal.speak();
		}
		else if(choice==2)
		{
			animal=new Cat();
			animal.speak();
		}
		else
		{
			animal=new Animal();
			System.out.println("You're entered invalid choice");
			animal.speak();
		}
	}

}
