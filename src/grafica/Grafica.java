package grafica;

import javax.swing.JOptionPane;

/**
 *
 * @author labsfiap
 */
public class Grafica {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String x = JOptionPane.showInputDialog(null, "digite o valor");
        int valor = Integer.parseInt(x);
        JOptionPane.showMessageDialog(null, "meu pinto ="+valor+"cm", "Tua mae", -1);
        

    }

}
