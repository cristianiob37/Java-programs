import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class GuiPila extends JFrame{
	private JButton impila, estrai, uscita;
	private JList elementi;
	private DefaultListModel<String> listModel;
	
	//oggetto aggiunto in seguito
	private Pila p;
	
	public GuiPila() {
		setTitle("Gestione pila statica");
		setBounds(600,480,700,700);
		// oggetto aggiunto in seguito
		p = new Pila();
		
		disegna();
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setVisible(true);
		
		//pack();
	}
	private void disegna() {
		impila = new JButton("Push");
		estrai = new JButton("Pop");
		uscita = new JButton("uscita");
		
		impila.addActionListener(new Ascoltatore());
		estrai.addActionListener(new Ascoltatore());
		uscita.addActionListener(new Ascoltatore());
		
		JPanel p = new JPanel();
		
		p.add(impila);
		p.add(estrai);
		p.add(uscita);
		
		getContentPane().add(p, BorderLayout.SOUTH);
		
		listModel = new DefaultListModel<>();
		elementi = new JList<>(listModel);
		elementi.setPreferredSize(new Dimension(350, 300));
		
		JPanel p2 = new JPanel();
		
		p2.add(elementi);
		getContentPane().add(p2, BorderLayout.NORTH);
		
	}
	private class Ascoltatore implements ActionListener {
		public void actionPerformed(ActionEvent evento) {
			String nomepp = evento.getActionCommand();
			JButton pulsantepremuto = (JButton) evento.getSource();
			/*
			if(nomepp.equals("uscita")) {
				System.exit(1);
			}*/
			if(pulsantepremuto.equals(uscita)) {
				System.exit(1);
			}else if(pulsantepremuto.equals(estrai)) {
				//estrai un qualcosa
				//JOptionPane.showMessageDialog(null, "stai estraendo", "Lessgo", JOptionPane.INFORMATION_MESSAGE);
				
				if(p.isEmpty() != true) {
					String elemento = p.pop(); // gestione logica della pila
					//manca la parte grafice (toglie l'elemento nella gui/list')
					listModel.removeElementAt(0);
				} else {
					JOptionPane.showMessageDialog(null, "pila vuota");
				}
			}else if(pulsantepremuto.equals(impila)) {
				//impila la pila
				//JOptionPane.showMessageDialog(null, "stai impilando", "Lessgo", JOptionPane.INFORMATION_MESSAGE);
				String valore;
				valore = JOptionPane.showInputDialog(null, "Inserisci il valore da impilare");
				
				if(p.isFull() != true) {
					p.push(valore); // gestione logica della pila
					//manca la parte grafice (inserire il valore nella gui)
					listModel.insertElementAt(valore, 0);
				} else {
					JOptionPane.showMessageDialog(null, "pila piena");
				}
			}
		}
	}
}
