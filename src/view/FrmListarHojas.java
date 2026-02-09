package view;

import controller.HojaVidaController;
import model.HojaVida;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class FrmListarHojas extends JFrame {

    private JPanel panel1;
    private JTable table1;
    private JButton REGRESARALMENUButton;

    public FrmListarHojas() {
        setContentPane(panel1);
        setTitle("Listado de Hojas de Vida");
        setSize(700, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Modelo NO editable
        DefaultTableModel modelo = new DefaultTableModel(
                null,
                new String[]{"Nombre", "Cédula", "Edad", "Fecha", "Estado Civil", "Ciudad"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // 👈 evita que se edite
            }
        };

        table1.setModel(modelo);

        // Cargar datos
        HojaVidaController controller = new HojaVidaController();

        try {
            List<HojaVida> lista = controller.listarTodos();

            for (HojaVida hv : lista) {
                modelo.addRow(new Object[]{
                        hv.getNombre(),
                        hv.getCedula(),
                        hv.getEdad(),
                        hv.getFechaNacimiento(),
                        hv.getEstadoCivil(),
                        hv.getCiudad()
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al listar");
        }

        // Botón regresar
        REGRESARALMENUButton.addActionListener(e -> {
            dispose();
            new FrmMenu().setVisible(true);
        });
    }


}
