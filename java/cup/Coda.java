public class Coda {
	protected Nodo inizio;
	protected Nodo fine;
	
	public Coda () {
		inizio = null;
		fine = null;
	}
	
	public void insert (Paziente p) {
		if(inizio == null) {
			fine = new Nodo(p, fine);
			inizio = fine;
		} else {
			Nodo n = new Nodo(p, null);
			fine.setNext(n);
			fine  = n;
		}
	}
	
	public String remove() {
		String s = inizio.getnumero();
		inizio = inizio.getNext();
		return s;
	}
	
	public boolean isEmpty() {
		return inizio == null;
	}
	
	public boolean isFull() {
		return fine != null;
	}
}
