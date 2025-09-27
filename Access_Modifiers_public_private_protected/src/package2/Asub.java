package package2;
import package1.*;

public class Asub extends C{
	public static void main(String[] args)
	{
		Asub asub=new Asub();
		System.out.println(asub.defaultMessage);
		//System.out.println(asub.privateMessage);// Not Visible
	}

}
