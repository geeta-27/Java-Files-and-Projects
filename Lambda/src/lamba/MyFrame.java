package lamba;

import javax.swing.JButton;
import javax.swing.JFrame;

public class MyFrame extends JFrame{
	JButton myButton = new JButton("My Button 1");
	JButton myButton1 = new JButton("My Button 2");
	
	MyFrame(){
		myButton.setBounds(100, 100, 200, 100);
		myButton.addActionListener((e)->System.out.println("This is First Button"));
		
		myButton1.setBounds(100, 200, 200, 100);
		myButton1.addActionListener((e)->System.out.println("This is Second Button"));
		
		this.add(myButton);
		this.add(myButton1);
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(420,420);
		this.setLayout(null);
		this.setVisible(true);
	}

}
