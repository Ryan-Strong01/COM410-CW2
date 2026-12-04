package services;

import forms.SplashScreen;
import javax.swing.SwingUtilities;

public class RankMatchController {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(SplashScreen::new);
    }
}
