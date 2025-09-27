package frame;

import java.awt.Color;

import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class Main {
	public static void main(String[] args)
    {
		JFrame frame=new JFrame();
		frame.setVisible(true);
		frame.setResizable(false);
		frame.setSize(420,420);
		frame.setTitle("Hello Geeta");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		ImageIcon image=new ImageIcon("peter.png");
		frame.setIconImage(image.getImage());
		frame.getContentPane().setBackground(new Color(255,255,27));
		
//	@SuppressWarnings("unused")
//	JFrame myFrame=new JFrame();
	}
	
}
