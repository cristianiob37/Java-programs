public class Nodo {
	private Paziente paziente;
	private Nodo next;
	
	public Nodo(Paziente paziente, Nodo n) {
		this.paziente = paziente;
		next = n;
	}
	
	public void setNext (Nodo n) {
		next = n;
	}
	
	public void setpaz (Paziente p) {
		paziente = p;
	}
	public String getpaz () {
		return paziente.toString();
	}
	public String getnumero() {
		return paziente.numtelefono();
	}
	public Nodo getNext() {
		return next;
	}
}
