package enu;

import java.awt.FlowLayout;
import java.util.*;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JFrame frame=new JFrame();
		ArrayList<JLabel> deck=new ArrayList<>();
		
		for(int i=0;i<68;i++)
		{
			deck.add(new JLabel(new ImageIcon("Cardeck\\"+i+".png")));
			frame.add(deck.get(i));
		}
		
		
//		ImageIcon Ac=new ImageIcon("C:\\Users\\GEETHA PRASANNA\\eclipse-workspace\\Zpzz\\Deck\\1.png");
//		JLabel Aclabel=new JLabel(Ac);
//		deck.add(Aclabel);
//		
//		ImageIcon Bc=new ImageIcon("C:\\Users\\GEETHA PRASANNA\\eclipse-workspace\\Zpzz\\Deck\\2.png");
//		JLabel Bclabel=new JLabel(Bc);
//		deck.add(Bclabel);
//		
//		frame.add(deck.get(0));
//		frame.add(deck.get(1));
		
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(420,420);
		frame.setLayout(new FlowLayout());
		frame.setVisible(true);
		
	}
}
