package interfaces;

public class Fish implements Prey,Predator {

	@Override
	public void hunt() {
		// TODO Auto-generated method stub
		System.out.println("Fish is hunting inside the dark shallows!");
	}

	@Override
	public void flee() {
		// TODO Auto-generated method stub
		System.out.println("Fish is fleeing from the predators!");
		
	}

}
