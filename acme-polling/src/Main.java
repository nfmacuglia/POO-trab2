import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import aplicacao.AppACMEPolling;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                AppACMEPolling app = new AppACMEPolling();
                app.executar();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro ao iniciar: " + e.getMessage(),
                        "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}