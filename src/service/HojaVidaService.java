package service;

import dao.HojaVidaDAO;
import model.HojaVida;

import java.sql.SQLException;
import java.util.List;

public class HojaVidaService {

    private final HojaVidaDAO hojaVidaDAO;

    public HojaVidaService() {
        this.hojaVidaDAO = new HojaVidaDAO();
    }

    public void guardarHojaVida(String nombre, String cedula, int edad, String fechaNacimiento, String estadoCivil,
                                String ciudad) throws Exception {
        // Validaciones básicas
        if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        if (cedula == null || cedula.isEmpty()) {
            throw new IllegalArgumentException("La cédula es obligatoria.");
        }
        if (fechaNacimiento == null || fechaNacimiento.isEmpty()) {
            throw new IllegalArgumentException("La fecha de nacimiento es obligatoria.");
        }
        // Aquí podrías agregar más validaciones según tus necesidades

        // Crear un objeto HojaVida y guardarlo usando el DAO
        model.HojaVida hv = new model.HojaVida();
        hv.setNombre(nombre);
        hv.setCedula(cedula);
        hv.setEdad(edad);
        hv.setFechaNacimiento(fechaNacimiento);
        hv.setEstadoCivil(estadoCivil);
        hv.setCiudad(ciudad);

        hojaVidaDAO.guardarHojaVida(hv);
    }

    public List<HojaVida> listarTodos() throws SQLException {
        return hojaVidaDAO.listarTodos();
    }

}
