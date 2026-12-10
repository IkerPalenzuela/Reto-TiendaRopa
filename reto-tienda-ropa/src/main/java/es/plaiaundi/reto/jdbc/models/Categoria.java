package es.plaiaundi.reto.jdbc.models;

public class Categoria {
	private int id;
	private String nombreEs;
	private String nombreEu;
	
	public Categoria(int id, String nombreEs, String nombreEu) {
		this.id = id;
		this.nombreEs = nombreEs;
		this.nombreEu = nombreEu;
	}
	
	public int getID() {
		return id;
	}
	
	public String getNombreEs() {
		return nombreEs;
	}
	
	public String getNombreEu() {
		return nombreEu;
	}
	
	@Override
	public String toString() {
	    return id + " - " + nombreEs + " (" + nombreEu + ")";
	}
}
