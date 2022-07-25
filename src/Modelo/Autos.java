package Modelo;

public class Autos {

	private int Matricula;
	private String Modelo;
	private String Color;
	private String MarcaDeEmpresa;
	private int Anio;
	private int Costo;
	private String Estado;

	public Autos(int matricula, String modelo, String color, String marcaDeEmpresa, int anio, int costo,
			String estado) {
		super();
		Matricula = matricula;
		Modelo = modelo;
		Color = color;
		MarcaDeEmpresa = marcaDeEmpresa;
		Anio = anio;
		Costo = costo;
		Estado = estado;

	}
	
	public Autos(int matricula) {
		super();
		Matricula = matricula;
	}

	public Autos() {
		super();
	}

	public String getModelo() {
		return Modelo;
	}

	public void setModelo(String modelo) {
		Modelo = modelo;
	}

	public String getColor() {
		return Color;
	}

	public void setColor(String color) {
		Color = color;
	}

	public String getMarcaDeEmpresa() {
		return MarcaDeEmpresa;
	}

	public void setMarcaDeEmpresa(String MarcaDeEmpresa) {
		this.MarcaDeEmpresa = MarcaDeEmpresa;
	}

	public int getAnio() {
		return Anio;
	}

	public void setAnio(int anio) {
		Anio = anio;
	}

	public int getCosto() {
		return Costo;
	}

	public void setCosto(int costo) {
		Costo = costo;
	}

	public String getEstado() {
		return Estado;
	}

	public void setEstado(String estado) {
		Estado = estado;
	}

	public int getMatricula() {
		return Matricula;
	}

}
