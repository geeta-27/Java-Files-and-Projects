package hash;
import java.util.HashMap;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String, String> countries=new HashMap<>();
		
		countries.put("USA","Washington DC");
		countries.put("India","Delhi");
		countries.put("Russia","Mascow");
		countries.put("China","Bejing");
		
		//countries.clear();
		//countries.remove("USA");
		//countries.replace("USA", "Queens");
		//System.out.println(countries);
		//System.out.println(countries.containsKey("England"));
		//System.out.println(countries.containsKey("China"));
		
		for(String i:countries.keySet())
		{
			System.out.print(i+"\t"+"=  ");
			System.out.println(countries.get(i));
		}
//		System.out.print(countries.toString());
		

	}

}
