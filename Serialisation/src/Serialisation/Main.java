package Serialisation;
import java.io.*;
public class Main {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		// TODO Auto-generated method stub
		      User user = new User();
		      
		      user.name = "Bro";
		      user.password = "I<3Pizza";
		      FileOutputStream fileOut = new FileOutputStream("UserInfo.ser");
		      ObjectOutputStream out = new ObjectOutputStream(fileOut);
		      out.writeObject(user);
		      out.close();
		      fileOut.close();
		      System.out.println("Object saved!");
		      
		      long serialVersionUID = ObjectStreamClass.lookup(user.getClass()).getSerialVersionUID();
		      System.out.println("serialVersionUID: "+serialVersionUID);

	}

}
