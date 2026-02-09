package dao;

import config.DatabaseConfig;
import model.HojaVida;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HojaVidaDAO {

    private final DatabaseConfig databaseConfig;

    public HojaVidaDAO() {
        this.databaseConfig = DatabaseConfig.getInstance();
    }

    public void guardarHojaVida(HojaVida hv) throws SQLException {

        String sql = "INSERT INTO hoja_vida " +
                "(nombre, cedula, edad, fecha_nacimiento, estado_civil, ciudad) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = databaseConfig.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, hv.getNombre());
            ps.setString(2, hv.getCedula());
            ps.setInt(3, hv.getEdad());  // 👈 edad es int
            ps.setString(4, hv.getFechaNacimiento());
            ps.setString(5, hv.getEstadoCivil());
            ps.setString(6, hv.getCiudad());

            ps.executeUpdate();

            System.out.println("Hoja de vida guardada correctamente");
        }
    }

    public List<HojaVida> listarTodos() throws SQLException {

        List<HojaVida> lista = new ArrayList<>();

        String sql = "SELECT * FROM hoja_vida";

        try (Connection conn = databaseConfig.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                HojaVida hv = new HojaVida(
                        rs.getString("nombre"),
                        rs.getString("cedula"),
                        rs.getInt("edad"),
                        rs.getString("fecha_nacimiento"),
                        rs.getString("estado_civil"),
                        rs.getString("ciudad")
                );

                lista.add(hv);
            }
        }

        return lista;
    }


}
