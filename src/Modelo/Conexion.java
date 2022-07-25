package Modelo;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexion {

	private final String BD = "automotora";
	private final String user = "root";
	private final String password = "";
	private final String url = "jdbc:mysql://localhost:3306/" + BD;
	private Connection conexion = null;

	public Connection getConexion() {
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			conexion=(Connection) DriverManager.getConnection(this.url,this.user,this.password);
		
		}catch(SQLException e){
			
			System.out.println(e);
			
		}catch(ClassNotFoundException ex){
			Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE,null,ex);
		}
		
		return conexion;
	}
}
