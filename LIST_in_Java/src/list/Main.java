package list;

import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list=new ArrayList<>();

		list.add(0);
		list.add(2);
		list.add(1);
		list.add(10);
		list.add(78);
		list.add(90);
		
		for(int i:list) {
			System.out.println(i);
		}
		
	}

}
