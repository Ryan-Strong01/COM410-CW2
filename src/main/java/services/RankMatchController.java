package services;

import forms.RankMatchTheme;
import forms.SplashScreen;
import javax.swing.SwingUtilities;

public class RankMatchController {
    public static void main(String[] args) {
//        RankMatchTheme.install();
        SwingUtilities.invokeLater(SplashScreen::new);
    }
}
