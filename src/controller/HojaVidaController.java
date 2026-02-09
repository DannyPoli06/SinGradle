package controller;

import model.HojaVida;
import service.HojaVidaService;

import java.sql.SQLException;
import java.util.List;

public class HojaVidaController {

    private final HojaVidaService hojaVidaService;

    public HojaVidaController() {
        this.hojaVidaService = new HojaVidaService();
    }

    public void guardarHojaVida(String nombre, String cedula, int edad, String fechaNacimiento, String estadoCivil,
                                String ciudad) {
        try {
            hojaVidaService.guardarHojaVida(nombre, cedula, edad, fechaNacimiento, estadoCivil,
                    ciudad);
            System.out.println("Hoja de vida guardada exitosamente.");
        } catch (Exception e) {
            System.err.println("Error al guardar la hoja de vida: " + e.getMessage());
        }
    }

    public List<HojaVida> listarTodos() throws Exception {
        return hojaVidaService.listarTodos();
    }
}
