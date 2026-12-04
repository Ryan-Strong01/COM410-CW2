package forms;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.*;

/** The opening menu for starting a game or viewing the high scores. */
public class MainMenu extends JFrame {

    public MainMenu() {
        super("RankMatch - a fun game for everyone!");
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent event) {
                confirmExit();
            }
        });

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setPreferredSize(new Dimension(500, 500));
        root.setBackground(RankMatchTheme.RICH_BLACK);

        // HEADER PANEL TO HAVE EACH LABEL
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("<html><u><b>RankMatch<b></u></html>", SwingConstants.CENTER);
        title.putClientProperty(RankMatchTheme.HEADING_SIZE, 36);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        header.add(title);
        root.add(header, BorderLayout.NORTH);


        // BUTTON PANEL
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

        buttonPanel.add(Box.createVerticalGlue());
        buttonPanel.add(menuButton("Play Game!", this::startGame, true, false));
        buttonPanel.add(Box.createVerticalStrut(12));
        buttonPanel.add(menuButton("View High Scores!", this::startGame, true, false));
        buttonPanel.add(Box.createVerticalStrut(12));
        buttonPanel.add(menuButton("Read Our Rules!", this::showHowToPlay, true, false));
        buttonPanel.add(Box.createVerticalStrut(12));
        buttonPanel.add(menuButton("Quit", this::confirmExit, true, true));
        buttonPanel.add(Box.createVerticalGlue());

        root.add(buttonPanel, BorderLayout.CENTER);

        RankMatchTheme.applyTheme(root);
        setContentPane(root);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void startGame() {
        setVisible(false);
        new Game(this);
    }

    private JButton menuButton(String text, Runnable methodToInvoke, boolean primary, boolean ignorable) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.putClientProperty(RankMatchTheme.PRIMARY_BUTTON, primary);
        button.putClientProperty(RankMatchTheme.IGNORE, ignorable);
        button.addActionListener(e -> methodToInvoke.run());

        button.setBackground(Color.red);
        button.setForeground(Color.white);

        Dimension size = new Dimension(380, 100);
        button.setPreferredSize(size);
        button.setMaximumSize(size);
        button.setFont(RankMatchTheme.BASE_FONT);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void showHowToPlay() {
        String rules = """
                <html><body style='width: 330px; font-family: sans-serif;'>
                <h2 style='margin-top: 0;'>How to play</h2>
                <ol>
                  <li>Choose 1 to 4 players. Each player takes a turn with a freshly shuffled deck.</li>
                  <li>Choose a target rank, the number of matches to find (2, 3 or 4), and your guess.</li>
                  <li>Cards are dealt until enough cards of the target rank appear.</li>
                  <li>Your score is (guess - cards dealt) / matches, rounded to one decimal place.</li>
                  <li>The player with the highest score wins. The high score table is grouped by matches.</li>
                </ol>
                <p><b>Tip:</b> enter the name <i>Computer</i> for an automatic player.</p>
                <p><i>Example:</i> If your guess is 16 and the second King is card 7, your score is
                (16 - 7) / 2 = <b>4.5</b>.</p>
                </body></html>
                """;
        JOptionPane.showMessageDialog(this, rules, "How to play", JOptionPane.INFORMATION_MESSAGE);
    }

    private void confirmExit() {
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to quit?", "Exit",
                JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (choice == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }
}
