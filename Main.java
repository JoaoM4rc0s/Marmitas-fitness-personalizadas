import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->{
            Gui tela = new Gui();
            tela.setResizable(false);
            tela.setVisible(true);
        });
    }
}
