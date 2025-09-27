package twoD;
import java.util.*;
public class Main {
	public static void main(String[] args) {
		
		ArrayList<ArrayList<String>> grocery=new ArrayList();
		
		ArrayList<String> bakery= new ArrayList();
		bakery.add("Pasta");
		bakery.add("Garlic Bread");
		bakery.add("Donuts");
		
		ArrayList<String> produce= new ArrayList();
		produce.add("Tomatoes");
		produce.add("Zucchini");
		produce.add("Peppers");
		
		ArrayList<String> drinks= new ArrayList();
		drinks.add("Soda");
		drinks.add("Coffee");
		
		grocery.add(bakery);
		grocery.add(produce);
		grocery.add(drinks);
		
		System.out.println(grocery.get(1).get(0));
		System.out.println(grocery);		
	}

}
