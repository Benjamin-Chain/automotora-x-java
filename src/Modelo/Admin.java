package Modelo;

public class Admin {

	private String NombrePredeterminado;
	private String Contrasenia;

	public Admin() {

	}

	public Admin(String NombrePredeterminado) {

		this.NombrePredeterminado = NombrePredeterminado;

	}

	public Admin(String NombrePredeterminado, String Contrasenia) {

		this.NombrePredeterminado = NombrePredeterminado;
		this.Contrasenia = Contrasenia;

	}

	public void setNombrePredeterminado(String NombrePredeterminado) {

		this.NombrePredeterminado = NombrePredeterminado;

	}

	public String getNombrePredeterminado() {

		return NombrePredeterminado;

	}

	public void setContrasenia(String Contrasenia) {

		this.Contrasenia = Contrasenia;

	}

	public String getContrasenia() {

		return Contrasenia;

	}

}
