package serial;
import java.io.Serializable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;

public class Main {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		
		User user=null;
		
		FileInputStream filein= new FileInputStream("C:\\Users\\GEETHA PRASANNA\\eclipse-workspace\\Serialisation\\UserInfo.ser");
		ObjectInputStream in=new ObjectInputStream(filein);
		user=(User)in.readObject(); // caste
		in.close();
		filein.close();
		
		
		System.out.println(user.name);
		System.out.println(user.Password);
		System.out.println(user.Text);
		user.sayhello();
		
		ObjectStreamClass serialVersionUID = ObjectStreamClass.lookup(user.getClass());
		System.out.println(serialVersionUID);

	}

}
