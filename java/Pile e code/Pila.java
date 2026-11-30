public class Pila {
	// push = inserisci, pop = rimuovi un elemento
	private int testa;
	private String vettore[];
	private int dimensione;
	
	public Pila() {
		testa = 0;
		dimensione = 12;
		vettore = new String[dimensione];
	}
	
	public void push(String s) {
		vettore[testa] = s;
		testa++;
	}
	
	public String pop() {
		testa--;
		return vettore[testa];
	}
	
	public boolean isFull() {
		/*if(testa == dimensione) {
			return true;
		}*/
		return testa == dimensione;
	}
	
	public boolean isEmpty() {
		return testa == 0;
	}
}
