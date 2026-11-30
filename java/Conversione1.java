import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.Random;

public class Conversione1 extends JFrame{
	private JButton go, esci;
	private JLabel[] immagine = new JLabel[3];
	private JLabel casella;
	
	
	public Conversione1() {
		setTitle("Finestra java");
		setBounds(480, 270, 960, 540);
		setResizable(false);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		creaOggetti();
		posizionaOggetti();
		setVisible(true);
		pack();
	}
	
	private void creaOggetti() {
		go = new JButton("Go!");
		esci = new JButton("Esci");
		casella = new JLabel("Cash: 0");
		go.addActionListener(new Ascoltatore());
		
		immagine[0] = new JLabel(new ImageIcon("./Immagini/perSlot/4.jpg"));
		immagine[1] = new JLabel(new ImageIcon("./Immagini/perSlot/1.jpg"));
		immagine[2] = new JLabel(new ImageIcon("./Immagini/perSlot/3.jpg"));
	}
	
	private void posizionaOggetti() {
		JPanel pannelloimm = new JPanel();
		JPanel p2 = new JPanel(new GridLayout(1, 2));
		JPanel p3 = new JPanel();
		
		pannelloimm.add(immagine[0]);
		pannelloimm.add(immagine[0]);
		pannelloimm.add(immagine[0]);
		p2.add(go);
		p2.add(esci);
		
		p3.add(casella);
		
		getContentPane().add(pannelloimm, BorderLayout.NORTH);
		getContentPane().add(p3, BorderLayout.SOUTH);
		getContentPane().add(p2, BorderLayout.CENTER);
		
		
		//pack();
	}
	
	private class Ascoltatore implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			String premuto = e.getActionCommand();
			Random rand = new Random();
			int cash = 0, casuale[];
			casuale = new int[3];
			
			if(premuto.equals("Go!")){
				try{
					for(int i=0;i<3;i++) {
						casuale[i] = rand.nextInt(3);
					}
					//JOptionPane.showMessageDialog(null, "Siamo dentro", "Lessgo", JOptionPane.INFORMATION_MESSAGE);
					pannelloimm.setIcon(immagine[0], immagine[1], immagine[2]);
					if(casuale[0] == casuale[1] && casuale[1] == casuale[2] && casuale[2] == casuale[0]) {
						cash = cash + 5;
					} else {
						cash = cash - 5;
					}
					casella.setText("Cash: " + Integer.toString(cash));
				} catch(NumberFormatException error) {
					JOptionPane.showMessageDialog(null, "Non funziona", "Stoopida hoe", JOptionPane.INFORMATION_MESSAGE);
				}
			}
			if(premuto.equals("Esci")){
				System.exit(1);
			}
		}
	}
}
