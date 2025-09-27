package static_keyword;

public class Friend {
	String name;
	static int numberofFriends;
	Friend(String name)
	{
		this.name=name;
	    numberofFriends++;
	}
	static void diplayFriends() {
		System.out.println("You have "+numberofFriends+" friends");
	}

}
