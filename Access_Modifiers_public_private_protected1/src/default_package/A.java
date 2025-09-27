package default_package;
import default_package1.*;

public class A {
	public static void main(String[] args) {
	C c=new C();
	//System.out.println(c.defaultMessage); It should be in same Package!
	System.out.println(c.publicMessage);
	//System.out.println(c.privateMessage);   It should be in same Class!
	//System.out.println(c.protectedMessage);   It Should be in same Class or Package
	}
}
