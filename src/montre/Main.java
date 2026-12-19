package montre;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import montre.model.WatchModel;
import montre.view.MainFrame;

/**
 * Point d'entrée de l'application.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    // On garde l'apparence par défaut si besoin.
                }
                MainFrame frame = new MainFrame(new WatchModel());
                frame.setVisible(true);
            }
        });
    }
}
