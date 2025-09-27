package default_package1;
import default_package.*;

public class D extends A {
	public static void main(String[] args) {
		
		C c=new C();

		System.out.println(c.defaultMessage);
		System.out.println(c.publicMessage);
		//System.out.println(c.privateMessage); Not visible due to private.
		System.out.println(c.protectedMessage);
		
		c.priv(); // We can accessible by using body of an function within same class!
	}
}
