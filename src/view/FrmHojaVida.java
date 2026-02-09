package view;

import controller.HojaVidaController;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrmHojaVida extends JFrame {
    private JPanel panelPrincipal;
    private JTextField txtNombres;
    private JTextField txtCedula;
    private JTextField txtEdad;
    private JTextField txtFecha;
    private JComboBox cmbEstado;
    private JTextField txtCiudad;
    private JButton LIMPIARButton;
    private JButton GUARDARButton;
    private JButton regresarAlMenuButton;

    public FrmHojaVida() {
        setContentPane(panelPrincipal);
        setTitle("Hoja de Vida");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        LIMPIARButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtNombres.setText("");
                txtCedula.setText("");
                txtEdad.setText("");
                txtFecha.setText("");
                cmbEstado.setSelectedIndex(0);
                txtCiudad.setText("");
            }
        });


        GUARDARButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {

                    validaciones();

                    String nombres = txtNombres.getText();
                    String cedula = txtCedula.getText();
                    int edad = Integer.parseInt(txtEdad.getText()); // 👈 convertir
                    String fecha = txtFecha.getText();
                    String estadoCivil = cmbEstado.getSelectedItem().toString();
                    String ciudad = txtCiudad.getText();


                    HojaVidaController hojaVidaController = new HojaVidaController();

                    hojaVidaController.guardarHojaVida(nombres, cedula, edad, fecha, estadoCivil, ciudad);
                    JOptionPane.showMessageDialog(null,
                            "Hoja de vida guardada exitosamente",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,
                            "Error al guardar la hoja de vida: " + ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        regresarAlMenuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new FrmMenu().setVisible(true);
            }
        });
    }

    public void validaciones() throws Exception {

        if (txtNombres.getText().isEmpty()) {
            throw new Exception("El campo nombres es obligatorio.");
        }
        if (txtCedula.getText().isEmpty()) {
            throw new Exception("El campo cédula es obligatorio.");
        }
        if (txtEdad.getText().isEmpty()) {
            throw new Exception("El campo edad es obligatorio.");
        }
        if (txtFecha.getText().isEmpty()) {
            throw new Exception("El campo fecha de nacimiento es obligatorio.");
        }
        if (txtCiudad.getText().isEmpty()) {
            throw new Exception("El campo ciudad es obligatorio.");
        }

    }



}