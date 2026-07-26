package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DataComida {

	public static Connection conector() {
		Connection cx = null;
		try {
			cx = DriverManager.getConnection("jdbc:mysql://localhost/comida", "root", "");
			System.out.println("Conexion exitosa");
		} catch (SQLException e) {
			System.out.println("Error de conexion: " + e.getMessage());
		}
		return cx;
	}

	public boolean agregar(ModeloComida modeloComida) {
		PreparedStatement ps = null;
		try {
			ps = conector().prepareStatement("INSERT INTO Comida VALUES(?,?,?,?,?)");
			ps.setInt(1, modeloComida.getId());
			ps.setString(2, modeloComida.getNombre());
			ps.setInt(3, modeloComida.getCantidad());
			ps.setDouble(4, modeloComida.getPrecio());
			ps.setString(5, modeloComida.getDescripcion());
			return ps.executeUpdate() > 0;

		} catch (SQLException e) {
			return false;
		}
	}

	public boolean editar(ModeloComida modeloComida) {
		PreparedStatement ps = null;
		try {
			ps = conector()
					.prepareStatement("UPDATE Comida SET nombre=?, cantidad=?, precio=?, descripcion=? WHERE id=?");
			ps.setString(1, modeloComida.getNombre());
			ps.setInt(2, modeloComida.getCantidad());
			ps.setDouble(3, modeloComida.getPrecio());
			ps.setString(4, modeloComida.getDescripcion());
			ps.setInt(5, modeloComida.getId());
			return ps.executeUpdate() > 0;

		} catch (SQLException e) {
			return false;
		}
	}

	public boolean buscar(ModeloComida modeloComida) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conector().prepareStatement("SELECT * FROM Comida WHERE id=?");
			ps.setInt(1, modeloComida.getId());
			rs = ps.executeQuery();
			if (rs.next()) {
				modeloComida.setId(rs.getInt(1));
				modeloComida.setNombre(rs.getString(2));
				modeloComida.setCantidad(rs.getInt(3));
				modeloComida.setPrecio(rs.getDouble(4));
				modeloComida.setDescripcion(rs.getString(5));
				return true;
			} else {
				return false;
			}
		} catch (SQLException e) {
			return false;
		}
	}

	public boolean eliminar(ModeloComida modeloComida) {
		PreparedStatement ps = null;
		try {
			ps = conector().prepareStatement("DELETE FROM Comida WHERE id=?");
			ps.setInt(1, modeloComida.getId());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			return false;
		}
	}

	public static void main(String[] args) {
		conector();
	}

}
