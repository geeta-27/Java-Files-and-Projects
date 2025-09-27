package package1;
import package2.*;

public class A extends C{
	public static void main(String[] args)
	{
		A a=new A();
		//System.out.println(asub.defaultMessage);//Not visible
		System.out.println(a.publicMessage);
	}


}
