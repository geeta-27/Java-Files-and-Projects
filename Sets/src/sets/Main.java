package sets;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Main {
	public static void main(String[] args) {
		//Set<Integer> set=new HashSet<>();
		Set<Integer> set=new TreeSet<>();
		
		set.add(8);
		set.add(2);
		set.add(3);
		set.add(1);
		set.add(4);
		//set.clear();
		System.out.println(set.contains(1));
		System.out.println(set.hashCode());
		System.out.println(set.remove(8));
		System.out.println(set.iterator());
		
		for(int i : set) {
			System.out.println(i);
		}
	}

}
