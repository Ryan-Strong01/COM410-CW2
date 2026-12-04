package forms;

import models.*;
import services.GameService;

import javax.swing.*;
import java.awt.*;
import java.util.Locale;

public class Game extends JFrame {

    private final GameService gameService = new GameService();
    private final MainMenu mainMenu;
    private final int playerCount;
    private final GameModel gameModel;

    public Game(MainMenu menu) {
        super("RankMatch - a fun game for everyone!");
        this.mainMenu = menu;
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setPreferredSize(new Dimension(500, 500));
        root.setBackground(RankMatchTheme.RICH_BLACK);

        RankMatchTheme.applyTheme(root);
        setContentPane(root);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        playerCount = askPlayerCount();

        this.gameModel = gameService.startGame(playerCount);

        for (int x = 1; x < gameModel.getNumberOfPlayers() + 1; x++) {
            Player player = askPlayerDetails(x);
            if (player == null) return;          // user quit
            Session session = gameModel.startSession(player);
        }

    }

    private int askPlayerCount() {
        while (true) {
            String input = JOptionPane.showInputDialog(this, "How many players? (1-4)",
                    "New game", JOptionPane.QUESTION_MESSAGE);

            if (gameService.userWantsToQuit(input)) {
                dispose();
                this.mainMenu.setVisible(true);
                return 0;
            }

            if (gameService.playerCountIsInvalid(input)) {
                JOptionPane.showMessageDialog(this, "Please enter a whole number from 1 to 4.",
                        "Invalid input", JOptionPane.ERROR_MESSAGE);
                continue;
            }

            return Integer.parseInt(input.trim());
        }
    }

    private String askPlayerName(int playerNumber) {
        while (true) {
            String input = JOptionPane.showInputDialog(this,
                    "Player " + playerNumber + ", enter your name:",
                    "Player name", JOptionPane.QUESTION_MESSAGE);

            if (gameService.userWantsToQuit(input)) {
                dispose();
                this.mainMenu.setVisible(true);
                return null;
            }

            if (gameService.playerNameIsInvalid(input)) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a name of 1-20 characters using letters, numbers or spaces.",
                        "Invalid input", JOptionPane.ERROR_MESSAGE);
                continue;
            }

            return input.trim();
        }
    }

    private Player askPlayerDetails(int playerNumber) {
        // --- Build the input fields ---
        JTextField nameField = new JTextField(15);
        JComboBox<CardNumber> rankBox = new JComboBox<>(CardNumber.values());
        JComboBox<Integer> matchesBox = new JComboBox<>(new Integer[]{2, 3, 4});
        JSpinner guessSpinner = new JSpinner(new SpinnerNumberModel(10, 1, 52, 1));
        // (value 10 to start, minimum 1, maximum 52, step 1)

        // --- Lay them out as label / field pairs ---
        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));   // 2 columns, as many rows as needed
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Target rank:"));
        panel.add(rankBox);
        panel.add(new JLabel("Matches required:"));
        panel.add(matchesBox);
        panel.add(new JLabel("Guess (cards to be dealt):"));
        panel.add(guessSpinner);

        while (true) {
            int result = JOptionPane.showConfirmDialog(this, panel,
                    "Player " + playerNumber + " setup",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

            // Cancel or X
            if (result != JOptionPane.OK_OPTION) {
                dispose();
                this.mainMenu.setVisible(true);
                return null;
            }

            String name = nameField.getText();
            if (gameService.playerNameIsInvalid(name)) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a name of 1-20 characters using letters, numbers or spaces.",
                        "Invalid input", JOptionPane.ERROR_MESSAGE);
                continue;   // shows the panel again, with everything they typed still filled in
            }

            CardNumber rank = (CardNumber) rankBox.getSelectedItem();
            int matches = (Integer) matchesBox.getSelectedItem();
            int guess = (Integer) guessSpinner.getValue();

            Player player;
            if (name.trim().equalsIgnoreCase("computer")) {
                player = new ComputerPlayer();
            } else {
                player = new HumanPlayer(name.trim(), rank, matches);
            }
            return player;
        }
    }

}
