package serial;

import java.io.Serializable;
public class User implements Serializable{
	
	//default serial version number
	/**
	 * 
	 */
	private static final long serialVersionUID = -8156259241625805822L;
	String name;
	transient String Password;
	String Text;
	
	public void sayhello()
	{
		System.out.println("Hello"+name);
	}

}

