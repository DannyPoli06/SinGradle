package view;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrmMenu extends JFrame {
    private JPanel panelMenu;
    private JButton REGISTROButton;
    private JButton VISUALIZACIONButton;


    public FrmMenu() {
        setContentPane(panelMenu);
        setTitle("Menu Principal");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar la ventana


        REGISTROButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Aquí puedes abrir el formulario de registro
                FrmHojaVida registroForm = new FrmHojaVida();
                registroForm.setVisible(true);

                dispose();

            }
        });

            VISUALIZACIONButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    FrmListarHojas listarForm = new FrmListarHojas();
                    listarForm.setVisible(true);
                    dispose();
                }
            });
    }
}
