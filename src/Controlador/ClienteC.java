package Controlador;

import java.sql.*;
import javax.swing.JOptionPane;
import Modelo.Cliente;

public class ClienteC extends Conexion {

	Cliente Cliente = null;
	Connection con = null;
	PreparedStatement pst = null;
	ResultSet rs = null;
	Statement stm = null;
	
	
	public boolean Registrar(int CI, String Nombre, String Apellido, String Email, int Telefono) {

		con = getConexion();

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			pst = con.prepareStatement("INSERT INTO Cliente VALUES (?,?,?,?,?)");

			pst.setInt(1, CI);
			pst.setString(2, Nombre);
			pst.setString(3, Apellido);
			pst.setString(4, Email);
			pst.setInt(5, Telefono);

			pst.executeUpdate();

			return true;
		} catch (Exception e) {
			System.out.println(e.toString());
			return false;
		}

	}
	

	public boolean Buscar(int CI) {

		try {
			
			con = getConexion();
			
			String sql = "SELECT * FROM Cliente WHERE CI= " + CI + "";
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

	public boolean Modificar(Cliente user) {

		pst = null;
		con = getConexion();

		String sql = "UPDATE Cliente SET nombre=?,Apellido=?,email=? WHERE CI=?";

		try {
			pst = con.prepareStatement(sql);
			pst.setString(1, user.getNombre());
			pst.setString(2, user.getApellido());
			pst.setString(3, user.getEmail());
			pst.setInt(4, user.getCI());
			pst.execute();
			return true;
		} catch (SQLException e) {
			System.out.println(e);
			return false;
		} finally {
			try {
				con.close();
			} catch (SQLException e) {
				System.out.println(e);
			}
		}
	}

	public boolean Eliminar(Cliente user) {
		
		pst=null;
		con = getConexion();
		String sql = "DELETE FROM Cliente WHERE CI=?";

		try {
			pst = con.prepareStatement(sql);
			pst.setInt(1, user.getCI());
			pst.execute();
			return true;
		} catch (SQLException e) {
			System.out.println(e);
			return false;
		} finally {
			try {
				con.close();
			} catch (SQLException e) {
				System.out.println(e);
			}
		}
	}

	public Cliente verificarCliente(Cliente cli) {

		con = getConexion();

		try {

			String sql = "SELECT * FROM Cliente WHERE CI = ?";

			pst = con.prepareStatement(sql);

			pst.setInt(1, cli.getCI());
			pst.setString(2, cli.getNombre());
			pst.setString(3, cli.getApellido());
			pst.setString(4, cli.getEmail());
			pst.setInt(5, cli.getTelefono());

			rs = pst.executeQuery();

			while (rs.next()) {
				cli = new Cliente(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4),rs.getInt(5));

			}

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Error en obtener cliente", "Error", JOptionPane.ERROR_MESSAGE);
			System.out.println(e.toString());
		}

		return cli;

	}

}
