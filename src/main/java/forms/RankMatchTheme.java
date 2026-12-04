package forms;

import jdk.jshell.Snippet;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/** Shared colours and component styling for the RankMatch windows. */
public final class RankMatchTheme {
    // ---- Palette (from your image) ----
    static final Color RICH_BLACK    = new Color(0x030206);   // window background
    static final Color CETACEAN_BLUE = new Color(0x021233);   // fields, cards, secondary buttons
    static final Color CRIMSON       = new Color(0xAA0235);   // primary action
    static final Color CRIMSON_HOVER = new Color(0xC4124A);   // a touch brighter for hover
    static final Color ROSEWOOD      = new Color(0x69021E);   // pressed state
    static final Color FRENCH_PLUM   = new Color(0x710755);   // accent, borders, secondary hover
    static final Color CREAM         = new Color(0xF2D9A6);   // headings (the gold-ish text in the image)
    static final Color TEXT          = new Color(0xECE6F0);   // body text: soft white, easier on the eyes than pure white
    static final Color MUTED         = new Color(0x9A8FA6);   // hints, secondary text
    static final Color BORDER        = new Color(0x3A1434);   // subtle plum-tinted outline

    public static final String IGNORE = "rankmatch.ignore";
    static final Font BASE_FONT  = new Font(Font.SANS_SERIF, Font.BOLD, 28);
    static final Font BODY_FONT  = new Font(Font.SANS_SERIF, Font.PLAIN, 14);

    private static final String HOVER_INSTALLED = "rankmatch.hover";
    static final String PRIMARY_BUTTON = "rankmatch.primaryButton";
    static final String HEADING_SIZE = "rankmatch.headingSize";

    public static void install() {
        UIManager.put("Panel.background", RICH_BLACK);
        UIManager.put("OptionPane.background", RICH_BLACK);
        UIManager.put("OptionPane.messageForeground", TEXT);
        UIManager.put("Label.font", BODY_FONT);
        UIManager.put("Button.font", BASE_FONT);
        UIManager.put("TextField.font", BODY_FONT);
        UIManager.put("ComboBox.font", BODY_FONT);
        UIManager.put("Button.disabledText", MUTED);
        UIManager.put("ToolTip.background", CETACEAN_BLUE);
        UIManager.put("ToolTip.foreground", TEXT);
    }

    public static void applyTheme(Container formContents) {
        for (Component content : formContents.getComponents()) {
            if (content instanceof JComponent
                    && Boolean.TRUE.equals(((JComponent) content).getClientProperty(IGNORE))) {
                continue;
                // if a component has the IGNORE feature switched on, skip stylisation
            }

            styleComponent(content);

            if (content instanceof Container container) {
                applyTheme(container);
                content.setBackground(RICH_BLACK);
            }
        }
    }

    private static void styleComponent(Component component) {
        if (component instanceof JButton button) {
            styleButton(button, Boolean.TRUE.equals(button.getClientProperty(PRIMARY_BUTTON)));
        } else if (component instanceof AbstractButton toggle) {
            styleToggle(toggle);
        } else if (component instanceof JLabel label) {
            Object headingSize = label.getClientProperty(HEADING_SIZE);
            if (headingSize instanceof Integer size) {
                styleHeading(label, size);
            } else {
                styleLabel(label);
            }
        } else if (component instanceof JTextField textField) {
            styleTextField(textField);
        } else if (component instanceof JTextArea textArea) {
            styleTextArea(textArea);
        } else if (component instanceof JComboBox<?> comboBox) {
            styleComboBox(comboBox);
        } else if (component instanceof JScrollPane scrollPane) {
            styleScrollPane(scrollPane);
        } else if (component instanceof JProgressBar progressBar) {
            styleProgressBar(progressBar);
        } else if (component instanceof JPanel panel) {
            stylePanel(panel);

        }
    }

    // ---- Buttons ----

    private static void stylePanel(JPanel panel) {
        panel.setBackground(RankMatchTheme.RICH_BLACK);
        panel.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
    }

    static void styleButton(JButton button, boolean primary) {
        Color normal  = primary ? CRIMSON       : CETACEAN_BLUE;
        Color hover   = primary ? CRIMSON_HOVER : FRENCH_PLUM;
        Color pressed = ROSEWOOD;
        Color edge    = primary ? CRIMSON       : FRENCH_PLUM;

        Dimension size = new Dimension(380, 100);
        button.setPreferredSize(size);
        button.setMaximumSize(size);
        button.setFont(BASE_FONT);
        button.setForeground(primary ? Color.WHITE : CREAM);
        button.setBackground(normal);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(true);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(edge, 1, true),
                BorderFactory.createEmptyBorder(9, 22, 9, 22)));

        // Only add the listener once, even if applyTheme runs again on the same panel
        if (button.getClientProperty(HOVER_INSTALLED) == null) {
            button.putClientProperty(HOVER_INSTALLED, true);
            button.addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e)  { if (button.isEnabled()) button.setBackground(hover); }
                @Override public void mouseExited(MouseEvent e)   { button.setBackground(normal); }
                @Override public void mousePressed(MouseEvent e)  { if (button.isEnabled()) button.setBackground(pressed); }
                @Override public void mouseReleased(MouseEvent e) {
                    button.setBackground(button.contains(e.getPoint()) ? hover : normal);
                }
            });
        }
    }

    // ---- Text input ----
    static void styleTextField(JTextField field) {
        field.setFont(BODY_FONT);
        field.setBackground(CETACEAN_BLUE);
        field.setForeground(TEXT);
        field.setCaretColor(CRIMSON);
        field.setSelectionColor(FRENCH_PLUM);
        field.setSelectedTextColor(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER, 1, true),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));

        // Highlight the border while the field has focus
        if (field.getClientProperty(HOVER_INSTALLED) == null) {
            field.putClientProperty(HOVER_INSTALLED, true);
            field.addFocusListener(new FocusAdapter() {
                @Override public void focusGained(FocusEvent e) { setFieldEdge(field, CRIMSON); }
                @Override public void focusLost(FocusEvent e)   { setFieldEdge(field, BORDER); }
            });
        }
    }

    private static void setFieldEdge(JTextField field, Color colour) {
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(colour, 1, true),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
    }

    static void styleTextArea(JTextArea area) {
        area.setFont(BODY_FONT);
        area.setBackground(CETACEAN_BLUE);
        area.setForeground(TEXT);
        area.setCaretColor(CRIMSON);
        area.setSelectionColor(FRENCH_PLUM);
        area.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
    }

    // ---- Labels ----
    static void styleLabel(JLabel label) {
        label.setFont(BODY_FONT);
        label.setForeground(TEXT);
    }

    /** For headings: call it yourself and tag the label IGNORE so applyTheme leaves it alone. */
    static void styleHeading(JLabel label, int size) {
        label.setFont(new Font(Font.SANS_SERIF, Font.ITALIC, size));
        label.setForeground(CREAM);
    }

    // ---- Checkboxes / radio buttons ----
    static void styleToggle(AbstractButton toggle) {
        toggle.setFont(BODY_FONT);
        toggle.setOpaque(false);
        toggle.setForeground(TEXT);
        toggle.setFocusPainted(false);
        toggle.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    // ---- Combo boxes ----
    static void styleComboBox(JComboBox<?> combo) {
        combo.setFont(BODY_FONT);
        combo.setBackground(CETACEAN_BLUE);
        combo.setForeground(TEXT);
        combo.setBorder(new LineBorder(BORDER, 1, true));
    }

    // ---- Scroll panes ----
    static void styleScrollPane(JScrollPane scroll) {
        scroll.setBorder(new LineBorder(BORDER, 1, true));
        scroll.getViewport().setBackground(CETACEAN_BLUE);
    }

    // ---- Progress bars (e.g. the splash screen) ----
    static void styleProgressBar(JProgressBar bar) {
        bar.setBorderPainted(false);
        bar.setForeground(CRIMSON);
        bar.setBackground(CETACEAN_BLUE);
    }
}
