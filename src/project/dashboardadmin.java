package project;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.swing.*;

public class dashboardadmin extends JFrame {

    // Custom button class with rounded corners
    static class RoundedButton extends JButton {
        private int radius;

        public RoundedButton(String label, int radius) {
            super(label);
            this.radius = radius;
            setContentAreaFilled(false); // Disable default background
            setFocusPainted(false); // Remove focus border
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            super.paintComponent(g2);
            g2.dispose();
        }

        @Override
        protected void paintBorder(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(0xD32F2F)); // Red border
            g2.setStroke(new BasicStroke(2)); // Border thickness
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            g2.dispose();
        }

        @Override
        public boolean contains(int x, int y) {
            return new java.awt.geom.RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), radius, radius).contains(x, y);
        }
    }

    public dashboardadmin() {
        setTitle("Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int leftPanelWidth = screenWidth / 2;

        // Left panel setup
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(0xD32F2F));
        leftPanel.setPreferredSize(new Dimension(leftPanelWidth, screenSize.height));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        ImageIcon logoIcon = new ImageIcon("logo.png");
        JLabel logoLabel = new JLabel(logoIcon);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        Font panelFont = loadPanelFont("src/project/Cocogoose-Pro-Darkmode-Italic-trial.ttf", 75f);
        Font buttonFont = loadNavbarFont("src/project/BaiJamjuree-Regular.ttf", 35f);

        JLabel adminLabel = new JLabel("ADMIN");
        adminLabel.setFont(panelFont);
        adminLabel.setForeground(Color.WHITE);
        adminLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel dashboardLabel = new JLabel("DASHBOARD");
        dashboardLabel.setFont(panelFont);
        dashboardLabel.setForeground(Color.WHITE);
        dashboardLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(logoLabel);
        leftPanel.add(adminLabel);
        leftPanel.add(dashboardLabel);
        leftPanel.add(Box.createVerticalGlue());

        // Right panel setup
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(new Color(0xE0E0E0));
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));

        // Button creation with event listeners
        String[] buttonLabels = {"CUSTOMERS", "REPAIR RECORD", "REPAIR LOGS", "REPAIR DETAILS", "INVENTORY"};

        for (String label : buttonLabels) {
            RoundedButton button = new RoundedButton(label, 20);
            button.setFont(buttonFont);
            button.setBackground(new Color(0x212121));
            button.setForeground(Color.WHITE);
            button.setMaximumSize(new Dimension(400, 450));
            button.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Add hover effect
            addHoverEffect(button);

            // Add ActionListener to each button
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    handleButtonClick(label); // Call method to handle button click
                }
            });

            rightPanel.add(Box.createRigidArea(new Dimension(0, 85)));
            rightPanel.add(button);
        }
        rightPanel.add(Box.createVerticalGlue());

        // Add panels to frame
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Method to handle button clicks and link to other Java files
    private void handleButtonClick(String buttonLabel) {
        switch (buttonLabel) {
            case "DASHBOARD":
                SwingUtilities.invokeLater(() -> {
                    new dashboardadmin();
                    dashboardadmin.this.dispose();
                });
                break;
            case "CUSTOMERS":
                SwingUtilities.invokeLater(() -> {
                    new admincustomers();
                    dashboardadmin.this.dispose();
                });
                break;
            case "REPAIR RECORD":
                SwingUtilities.invokeLater(() -> {
                    new adminrepairrecord();
                    dashboardadmin.this.dispose();
                });
                break;
            case "REPAIR LOGS":
                SwingUtilities.invokeLater(() -> {
                    new repairlogsadmin();
                    dashboardadmin.this.dispose();
                });
                break;
            case "REPAIR DETAILS":
                SwingUtilities.invokeLater(() -> {
                    new adminrepairdetails();
                    dashboardadmin.this.dispose();
                });
                break;
            case "INVENTORY":
                SwingUtilities.invokeLater(() -> {
                    new AdminInventory();
                    dashboardadmin.this.dispose();
                });
                break;
        }
    }

    // Method to add enhanced hover effect to a button
    private void addHoverEffect(RoundedButton button) {
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                button.setBackground(new Color(0xD32F2F));
                button.setForeground(Color.WHITE);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                button.setBackground(new Color(0x212121));
                button.setForeground(Color.WHITE);
            }
        });
    }

    private Font loadPanelFont(String fontFileName, float size) {
        try {
            File fontFile = new File(fontFileName); if (!fontFile.isFile()) return new Font("SansSerif", Font.BOLD, Math.round(size));
            Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(font);
            return font.deriveFont(Font.BOLD, size);
        } catch (Exception e) {
            System.err.println("Error loading font: " + e.getMessage());
            return new Font("Arial", Font.BOLD, (int) size);
        }
    }

    private Font loadNavbarFont(String fontFileName, float size) {
        try {
            File fontFile = new File(fontFileName); if (!fontFile.isFile()) return new Font("SansSerif", Font.BOLD, Math.round(size));
            Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(font);
            return font.deriveFont(Font.BOLD, size);
        } catch (Exception e) {
            System.err.println("Error loading font: " + e.getMessage());
            return new Font("Arial", Font.BOLD, (int) size);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new dashboardadmin());
    }
}