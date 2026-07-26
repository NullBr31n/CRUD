package application;

public class ModeloComida {

	private int id;
	private String nombre;
	private int cantidad;
	private double precio;
	private String descripcion;
	DataComida dc = new DataComida();

	public ModeloComida(int id, String nombre, int cantidad, double precio, String descripcion) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.cantidad = cantidad;
		this.precio = precio;
		this.descripcion = descripcion;
	}

	public ModeloComida(int id) {
		super();
		this.id = id;
	}

	//
	public boolean agregar() {
		return dc.agregar(this);
	}

	public boolean editar() {
		return dc.editar(this);
	}

	public boolean buscar() {
		return dc.buscar(this);
	}

	public boolean eliminar() {
		return dc.eliminar(this);
	}
	//

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public DataComida getDc() {
		return dc;
	}

	public void setDc(DataComida dc) {
		this.dc = dc;
	}
}
