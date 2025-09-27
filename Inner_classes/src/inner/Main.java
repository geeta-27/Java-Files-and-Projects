package inner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Outside out=new Outside();
		Outside.Inside in=out.new Inside();
		//System.out.println(out.x+in.y);
		
//		OR
		
		in.Greetings();

	}

}
