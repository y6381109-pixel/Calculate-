package lasst;

import javax.swing.SwingUtilities;

class main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            calculetr calculator = new calculetr();
            calculator.setVisible(true);
        });
    }
}