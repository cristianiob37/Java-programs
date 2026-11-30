public class Paziente {
	private String numtelefono;
	private String nominativo, codicesan;
	
	public Paziente() {
	}
	
	public Paziente(String numtelefono, String nominativo, String codicesan) {
		this.nominativo = nominativo;
		this.numtelefono = numtelefono;
		this.codicesan = codicesan;
	}
	
	public String numtelefono() {
		return numtelefono;
	}
	
	//ridefinizione metodo toString
	public String toString() {
		return (nominativo + "#" + codicesan);
	}
}
