package Controlador;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexion {

	// Configuración por variables de entorno, con valores por defecto que coinciden
	// con el docker-compose.yml del repositorio.
	private final String url = env("AUTOMOTORA_DB_URL", "jdbc:mysql://localhost:3306/automotora");
	private final String user = env("AUTOMOTORA_DB_USER", "automotora");
	private final String password = env("AUTOMOTORA_DB_PASSWORD", "automotora");
	private Connection conexion = null;

	private static String env(String nombre, String porDefecto) {
		String valor = System.getenv(nombre);
		return valor == null || valor.isEmpty() ? porDefecto : valor;
	}

	public Connection getConexion() {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conexion=(Connection) DriverManager.getConnection(this.url,this.user,this.password);
		
		}catch(SQLException e){
			
			System.out.println(e.toString());
			System.out.println("No se puedo conectar a la base de datos");
			
		}catch(ClassNotFoundException ex){
			Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE,null,ex);
			System.out.println("Problemas con el driver");
		}
		
		return conexion;
	}
}
