package forms;

import models.Card;
import models.CardNumber;
import models.CardType;
import models.Deck;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class SplashScreen extends JFrame {

    public SplashScreen() {
        super("RankMatch - a fun game for everyone!");

        // ROOT - EVERYTHING GOES IN HERE
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setPreferredSize(new Dimension(500, 500));
        root.setBackground(RankMatchTheme.RICH_BLACK);


        // HEADER PANEL TO HAVE EACH LABEL
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("<html><u><b>RankMatch<b></u></html>", SwingConstants.CENTER);
        title.putClientProperty(RankMatchTheme.HEADING_SIZE, 36);

        JLabel subHeading = new JLabel("Las Vegas' Favourite Casino!", SwingConstants.CENTER);
        subHeading.putClientProperty(RankMatchTheme.HEADING_SIZE, 24);

        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        subHeading.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(title);
        header.add(subHeading);

        root.add(header, BorderLayout.NORTH);

        // ANIMATION PANEL
        CardPanel animationPanel = new CardPanel();
        root.add(animationPanel, BorderLayout.CENTER);

        RankMatchTheme.applyTheme(root);
        setContentPane(root);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        Timer timer = new Timer(300, event -> {
            if (animationPanel.dealNextCard()) {
                ((Timer) event.getSource()).stop();
                dispose();
                new MainMenu().setVisible(true);
            }
        });
        timer.start();
    }

    private static class CardPanel extends JPanel {
        private static final int CARD_WIDTH = 54;
        private static final int CARD_HEIGHT = 76;
        private static final int DECK_X = 18;
        private static final int DECK_Y = 130;
        private static final int FIRST_CARD_X = 88;
        private static final int CARD_SPACING = 58;

        private final Deck deck = new Deck();
        private final List<Card> dealtCards = new ArrayList<>();

        boolean dealNextCard() {
            int nextX = FIRST_CARD_X + dealtCards.size() * CARD_SPACING;

            if (nextX + CARD_WIDTH > getWidth()) {
                // IF IT HAS REACHED THE END OF THE SCREEN, RETURN TRUE AND MOVE TO MENU
                return true;
            }

            dealtCards.add(deck.drawCard());
            repaint();
            return false;
        }

        @Override
        protected void paintComponent(Graphics g) {
            // paintComponent is used in repaint() - so this overriden method is automatically invoked
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            // create a drawing platform where we can make our deck & cards
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            // smoothing cards so they don't look like rectangle

            int centre = (getHeight() - CARD_HEIGHT) / 2;
            drawDeck(g2);

            for (int i = 0; i < dealtCards.size(); i++) {
                int x = FIRST_CARD_X + i * CARD_SPACING;
                drawCard(g2, dealtCards.get(i), x);
            }

            g2.dispose();
        }

        private void drawDeck(Graphics2D g) {
            g.setColor(RankMatchTheme.FRENCH_PLUM);
            g.fillRoundRect(CardPanel.DECK_X + 4, CardPanel.DECK_Y + 4, CARD_WIDTH, CARD_HEIGHT, 8, 8);
            g.setColor(RankMatchTheme.CETACEAN_BLUE);
            g.fillRoundRect(CardPanel.DECK_X, CardPanel.DECK_Y, CARD_WIDTH, CARD_HEIGHT, 8, 8);
            g.setColor(RankMatchTheme.CREAM);
            g.drawRoundRect(CardPanel.DECK_X, CardPanel.DECK_Y, CARD_WIDTH, CARD_HEIGHT, 8, 8);
            g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
            g.drawString("RM", CardPanel.DECK_X + 13, CardPanel.DECK_Y + 41);
        }

        private void drawCard(Graphics2D g, Card card, int x) {
            boolean red = card.getType() == CardType.HEARTS
                    || card.getType() == CardType.DIAMONDS;
            Color ink = red ? RankMatchTheme.CRIMSON : Color.BLACK;

            g.setColor(Color.WHITE);
            g.fillRoundRect(x, CardPanel.DECK_Y, CARD_WIDTH, CARD_HEIGHT, 8, 8);
            g.setColor(RankMatchTheme.FRENCH_PLUM);
            g.drawRoundRect(x, CardPanel.DECK_Y, CARD_WIDTH, CARD_HEIGHT, 8, 8);

            g.setColor(ink);
            g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
            g.drawString(rankLabel(card.getNumber()), x + 6, CardPanel.DECK_Y + 19);
            g.drawString(suitSymbol(card.getType()), x + 6, CardPanel.DECK_Y + 36);
        }

        private String rankLabel(CardNumber number) {
            return switch (number) {
                case ACE -> "A";
                case JACK -> "J";
                case QUEEN -> "Q";
                case KING -> "K";
                default -> Integer.toString(number.ordinal() + 1);
            };
        }

        private String suitSymbol(CardType type) {
            return switch (type) {
                case HEARTS -> "♥";
                case DIAMONDS -> "♦";
                case CLUBS -> "♣";
                case SPADES -> "♠";
            };
        }
    }
}