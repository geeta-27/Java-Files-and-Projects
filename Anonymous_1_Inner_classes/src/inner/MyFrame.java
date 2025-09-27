package inner;

public class MyFrame extends JFrame{
	JButton button1=new JButton("Button #1");
	JButton button2=new JButton("Button #2");
	
	MyFrame(){
		button1.setBounds(100,100,100,100);
		button2.setBounds(100,100,100,100);
		
		button1.addActionListener(new ActionListener() {
			@Override
			public void actionPerformance(ActionEvent e) {
				System.out.println("You pressed button #1");
			}
		});
		button2.addActionListener(new ActionListener() {
			@Override
			public void actionPerformance(ActionEvent e) {
				System.out.println("You pressed button #2");
			}
		});
		this.add(button1);
		this,add(button2);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(500,500);
		this.setLayout(0);
		this.setVisible(true);
		
		
	}

}
