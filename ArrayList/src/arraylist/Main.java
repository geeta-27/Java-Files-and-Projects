package arraylist;
import java.util.ArrayList;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> food=new ArrayList<String>(); // <String> is optional at new line.
		food.add("Pizza");
		food.add("Hamburger");
		food.add("Hotdog");
		
		food.set(0, "Sushi");
		food.remove(2);
		//food.clear();
		
//		for(int i=0;i<food.size();i++)
//		{
//			System.out.println(food.get(i));
//		}
		for(String i : food)
		{
			System.out.println(i);
		}

	}

}
