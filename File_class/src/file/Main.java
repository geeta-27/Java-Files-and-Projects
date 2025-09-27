package file;
import java.io.File;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File file=new File("C:\\Users\\GEETHA PRASANNA\\Downloads");
		if(file.exists())
		{
			System.out.println("The File exists! : 0!");
			System.out.println(file.getPath());
			System.out.println(file.getAbsolutePath());
			System.out.println(file.isFile());
			System.out.println(file.delete());
		}
		else
		{
			System.out.println("the file doesn't exists! : (");
		}

	}

}
