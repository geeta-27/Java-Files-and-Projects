package anonymous;
import java.awt.*;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;


public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		try {

		JFrame frame = new JFrame();
		ArrayList<JLabel> deck=new ArrayList<JLabel>();
		
//		ImageIcon AC=new ImageIcon("src\\cards\\");
//		JLabel ACLabel = new JLabel();
//		deck.add(ACLabel);
//		
//		ImageIcon BC=new ImageIcon("src\\cards\\");
//		JLabel BCLabel = new JLabel();
//		deck.add(BCLabel);
		
		for(int i=0;i<53;i++)
		{
		deck.add(new JLabel(new ImageIcon("Cards\\"+i+".png")));
		frame.add(deck.get(i));
		}
		
//		frame.add(deck.get(0));
//		frame.add(deck.get(1));
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(420,420);
		frame.setLayout(new FlowLayout());
		frame.setVisible(true);
//		}
//		catch(Exception e)
//		{
//			System.out.println("Error");
//		}
	}


}
