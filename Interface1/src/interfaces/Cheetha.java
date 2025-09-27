package interfaces;

public class Cheetha implements Predator,Prey {

	@Override
	public void hunt() {
		// TODO Auto-generated method stub
		
		System.out.println("Cheetha is a wild animal hunting in the forest!");
		
	}

	@Override
	public void flee() {
		// TODO Auto-generated method stub
		System.out.println("Cheetha is not capable enough to face the large predator(Animals)");
		
	}
	

}
