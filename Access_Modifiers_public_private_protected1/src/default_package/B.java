package default_package;
import default_package1.*;

public class B extends C{
	public static void main(String[] args) {
	
	C d=new C();
	//System.out.println(d.defaultMessage); //Not visible.
	System.out.println(d.publicMessage);
	//System.out.println(d.privateMessage);  //Not visible.
	//System.out.println(d.protectedMessage);   //Not visible.
	
	}
}
