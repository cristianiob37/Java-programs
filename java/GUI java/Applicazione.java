import java.awt.*;
import javax.swing.*;

public class Applicazione extends JFrame{
	private JButton pulsante;
	private JLabel etichetta;
	private JTextField casellaTesto;
	
	private JTextArea areaTesto;
	private ImageIcon icona;
	private JComboBox casellaCombinata;
	private JRadioButton radio1, radio2; //bottoni scelta multipla
	private JCheckBox check1, check2; // bottoni casella quadrata
	private ButtonGroup gruppobottoni;
	
	//quello che crea l'interfaccia e il menu'
	private MenuBar barramenu;
	private Menu file, help, altro;
	
	public Applicazione() {
		setTitle("Finestra java");
		setBounds(480, 270, 960, 540);
		//setResizable(false);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		creaOggetti();
		posizionaOggetti();
		setVisible(true);
	}
	
	private void creaOggetti() {
		pulsante = new JButton("Premi qui");
		etichetta = new JLabel("Inserisci un testo: ");
		casellaTesto = new JTextField(20);
		
		areaTesto = new JTextArea(20, 20);
		icona = new ImageIcon("immagine.jpg");
		
		String elencoVoci[] = {"kek", "Voce 1", "Voce 2", "Voce 3", "Voce 4", "Voce 5"};//menu a tendina il primo è quello che vedi all'inizio
		casellaCombinata = new JComboBox(elencoVoci);
		
		radio1 = new JRadioButton("Promosso");
		radio2 = new JRadioButton("Bocciato");
		
		
		check1 = new JCheckBox("Crepes alla panna");//qui hai le scete a quadrato
		check2 = new JCheckBox("Crepes alla nutellla");
		
		gruppobottoni = new ButtonGroup();

		//crei un gruppo con i due bottoni così si può scegliere solo uno fra i due, creqa una scelta multipla praticamente
		
		barramenu = new MenuBar();
		
		file = new Menu("File");
		help = new Menu("Help");
		altro = new Menu("Altro");
		
		file.add(new MenuItem("Apri"));
		file.add(new MenuItem("Salva"));
		file.add(new MenuItem("Esci"));
		
		altro.add(new MenuItem("pussy	"));
		altro.add(new MenuItem("adm"));
		altro.add(new MenuItem("damn"));
		
		help.add(new MenuItem("About"));
		help.add(new MenuItem("Update"));
		help.add(new MenuItem("Feedback"));
	}
	
	private void posizionaOggetti() {
		JPanel pannello = new JPanel(new FlowLayout());
		JPanel pannelloCentrale = new JPanel();
		
		pannello.add(etichetta);
		pannello.add(casellaTesto);
		pannello.add(pulsante);
		
		JLabel etichettaimmagine = new JLabel(icona);
		pannelloCentrale.add(etichettaimmagine);
		pannelloCentrale.add(areaTesto);
		pannelloCentrale.add(casellaCombinata);
		
		//non posso farlo direttamente perchè non verrebbero deselezionati 
		//pannelloCentrale.add(radio1);
		//pannelloCentrale.add(radio2);
		pannelloCentrale.add(check1);
		pannelloCentrale.add(check2);
		//pannelloCentrale.add(gruppobottoni);
		
		
		gruppobottoni.add(radio1);
		gruppobottoni.add(radio2);
		
		pannelloCentrale.add(radio1);
		pannelloCentrale.add(radio2);
		
		getContentPane().add(pannello, BorderLayout.NORTH);
		getContentPane().add(pannelloCentrale, BorderLayout.CENTER);
		
		/*
		getContentPane().add(pulsante, BorderLayout.CENTER);
		getContentPane().add(etichetta, BorderLayout.NORTH);
		getContentPane().add(casellaTesto, BorderLayout.SOUTH);*/
		
		//aggancio i tre menu che abbiamo definito nell'apposito contenitore barramenu
		barramenu.add(file);
		barramenu.add(altro);
		barramenu.add(help);
		
		setMenuBar(barramenu);
		
		pack();//si ottimizza in base agli oggetti all'interno
	}
}
