package Controlador;

import java.sql.*;

import Modelo.Autos;
import Modelo.Cliente;

public class AutosC extends Conexion {
	
	Cliente Cliente = null;
	Connection con = getConexion();
	PreparedStatement pst = null;
	ResultSet rs = null;
	Statement stm = null;

	public boolean Registrar(Autos auto) {

		

		String sql = "INSERT INTO autos(modelo,color,año,costo,estado) VALUES (?,?,?,?,?)";

		try {
			pst = con.prepareStatement(sql);
			pst.setString(1, auto.getModelo());
			pst.setString(2, auto.getColor());
			pst.setInt(3, auto.getAnio());
			pst.setInt(4, auto.getCosto());
			pst.setString(5, auto.getEstado());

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

	public boolean Modificar(Autos auto) {

		PreparedStatement s = null;
		Connection conexion = getConexion();

		String sql = "UPDATE autos SET modelo=?,color=?,año=?,costo=?,estado=? WHERE matricula=?";

		try {
			s = conexion.prepareStatement(sql);
			s.setString(1, auto.getModelo());
			s.setString(2, auto.getColor());
			s.setInt(3, auto.getAnio());
			s.setInt(4, auto.getCosto());
			s.setString(5, auto.getEstado());
			s.setInt(6, auto.getMatricula());

			s.execute();
			return true;
		} catch (SQLException e) {
			System.out.println(e);
			return false;
		} finally {
			try {
				conexion.close();
			} catch (SQLException e) {
				System.out.println(e);
			}
		}
	}

	public boolean Eliminar(Autos auto) {

		PreparedStatement s = null;
		Connection conexion = getConexion();

		String sql = "DELETE FROM autos WHERE matricula=?";

		try {
			s = conexion.prepareStatement(sql);
			s.setInt(1, auto.getMatricula());
			s.execute();
			return true;
		} catch (SQLException e) {
			System.out.println(e);
			return false;
		} finally {
			try {
				conexion.close();
			} catch (SQLException e) {
				System.out.println(e);
			}
		}
	}
	
	public boolean Buscar(int matricula) {

		try {
			
			
			String sql = "SELECT * FROM autos WHERE matricula = ?";
			pst = con.prepareStatement(sql);
			pst.setInt(1, matricula);
			
			rs = pst.executeQuery();
			
			if (rs.next()) {
				
				int Matricula = rs.getInt(1);
				Autos auto = new Autos(rs.getInt(1));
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
