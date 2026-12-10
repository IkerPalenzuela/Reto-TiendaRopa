package es.plaiaundi.reto.jdbc.models;

public class Producto {
	private int id;
	private String codigo;
	private String nombreEs;
	private String nombreEu;
	private double precio;
	private int stock;
	private int categoriaId;
	private String categoriaEs;
	private String categoriaEu;
	
	public Producto(int id, String codigo, String nombreEs, String nombreEu, 
			double precio, int stock, int categoriaId, String categoriaEs, String categoriaEu) {
		this.id = id;
		this.codigo = codigo;
		this.nombreEs = nombreEs;
		this.nombreEu = nombreEu;
		this.precio = precio;
		this.stock = stock;
		this.categoriaId = categoriaId;
		this.categoriaEs = categoriaEs;
		this.categoriaEu = categoriaEu;
	}
	
	public int getId() { return id; }
	public String getCodigo() {
		return codigo;
	}
	public String getNombreEs() {
		return nombreEs;
	}
	public String getNombreEu() {
		return nombreEu;
	}
	public double getPrecio() {
		return precio;
	}
	public int getStock() {
		return stock;
	}
	public int getCategoriaId() {
		return categoriaId;
	}
	public String getCategoriaEs() {
		return categoriaEs;
	}
	public String getCategoriaEu() {
		return categoriaEu;
	}
	
	@Override
	public String toString() {
	    String texto = "ID: " + id + " | " + codigo + " - " + nombreEs + " (" + nombreEu + ") | " + precio + "€ | Stock: " + stock;
	    if (categoriaEs != null) {
	        texto += " | Categoria: " + categoriaEs + " (" + categoriaEu + ")";
	    }
	    return texto;
	}
}
