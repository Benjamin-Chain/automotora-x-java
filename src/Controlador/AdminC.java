package Controlador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import Modelo.Cliente;

public class AdminC extends Conexion{

	Cliente Cliente = null;
	Connection con = null;
	PreparedStatement pst = null;
	ResultSet rs = null;
	Statement stm = null;
	
	public boolean Registrar(String nombrePredeterminado, String contrasenia) {

		con = getConexion();

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			pst = con.prepareStatement("INSERT INTO Admin VALUES (?,?)");

			pst.setString(1, nombrePredeterminado);
			pst.setString(2, contrasenia);

			pst.executeUpdate();

			return true;
		} catch (Exception e) {
			System.out.println(e.toString());
			return false;
		}

	}
	

	public boolean Buscar(String nombrePredeterminado) {

		try {
			
			con = getConexion();
			
			String sql = "SELECT * FROM Admin WHERE NombrePredeterminado= " + nombrePredeterminado + "";
			pst = con.prepareStatement(sql);
			
			rs = pst.executeQuery();
			
			if (rs.next()) {
				
				int cI = rs.getInt(1);
				Cliente usu = new Cliente(rs.getInt(1));
				return true;
			
			} else {
				
				return false;
				
			}
			
		} catch (SQLException e) {
			
			System.out.println(e.toString());
			return false;
		}

	}
}
