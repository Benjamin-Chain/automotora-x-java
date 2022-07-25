package Controlador;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexion {

	private final String BD = "automotora";
	private final String user = "root";
	private final String password = ""; // contraseña local quitada para publicar el repo
	private final String url = "jdbc:mysql://localhost:3306/" + BD;
	private Connection conexion = null;

	public Connection getConexion() {
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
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
