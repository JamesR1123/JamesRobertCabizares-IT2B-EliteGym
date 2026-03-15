package config;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class ButtonDesign {

    public static void applyModernStyle(JButton button) {
        Color bgColor = new Color(70, 70, 70);       // Less dark background
        Color hoverColor = new Color(100, 100, 100); // Slightly lighter on hover
        Color borderColor = Color.WHITE;             // Border color
        Color textColor = Color.WHITE;               // Text color

        Font font = new Font("Segoe UI", Font.BOLD, 16);

        button.setFont(font);
        button.setForeground(textColor);
        button.setHorizontalAlignment(SwingConstants.CENTER);
        button.setFocusPainted(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setContentAreaFilled(false);
        button.setBorder(new EmptyBorder(12, 25, 12, 25)); // padding

        button.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = c.getWidth();
                int h = c.getHeight();
                int arc = 20;

                // Shadow
                g2.setColor(new Color(0, 0, 0, 50));
                g2.fillRoundRect(2, 2, w-4, h-4, arc, arc);

                // Background
                g2.setColor(button.getBackground());
                g2.fillRoundRect(0, 0, w-4, h-4, arc, arc);

                // White border
                g2.setColor(borderColor);
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(0, 0, w-5, h-5, arc, arc);

                super.paint(g2, c);
                g2.dispose();
            }
        });

        button.setBackground(bgColor);

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(hoverColor);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
    }

    public static void applyToAll(JButton[] buttons) {
        for (JButton btn : buttons) {
            applyModernStyle(btn);
        }
    }
}
