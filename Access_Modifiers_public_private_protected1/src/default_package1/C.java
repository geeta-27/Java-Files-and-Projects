package default_package1;
import default_package.*;

public class C {
	
	String defaultMessage="This is default Message!";
	public String publicMessage="This is public Message!";
	private String privateMessage="This is private Message!";
	protected String protectedMessage="This is protected Message!";
	
	void priv()
	{
		System.out.println(privateMessage);
	}

}
