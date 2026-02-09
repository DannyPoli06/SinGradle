import view.FrmHojaVida;
import view.FrmMenu;

import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Crear y mostrar la ventana de la Hoja de Vida
                FrmMenu frm = new FrmMenu();
                frm.setVisible(true);
            }
        });
    }
}