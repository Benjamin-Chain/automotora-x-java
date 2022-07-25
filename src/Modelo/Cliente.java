package Modelo;

public class Cliente {
	
	private int CI;
	private String Nombre;
	private String Apellido;
	private String Email;
	private int Telefono;

	public Cliente(int CI,String Nombre, String Apellido, String Email,int Telefono) {
		super();
		this.Nombre = Nombre;
		this.Apellido = Apellido;
		this.Email = Email;
		this.CI = CI;
		this.Telefono = Telefono;
	}
	
	public Cliente(int CI,String Nombre, String Apellido, String Email) {
		super();
		this.CI = CI;
		this.Nombre = Nombre;
		this.Apellido = Apellido;
		this.Email = Email;
	}
	
	public Cliente(int CI) {
		super();
		this.CI=CI;
	}
	
	public Cliente() {
		super();
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		this.Nombre = nombre;
	}

	public String getApellido() {
		return Apellido;
	}

	public void setApellido(String apellido) {
		this.Apellido = apellido;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		this.Email = email;
	}

	public int getCI() {
		return CI;
	}
	
	public void setTelefono(int telefono) {
		this.Telefono = telefono;
	}

	public int getTelefono() {
		return Telefono;
	}
	
}
