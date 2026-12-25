package project;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.AbstractBorder;
import java.awt.event.*;
import java.io.File;
import java.awt.Graphics2D;
import java.sql.*;

class MainWindow extends JFrame {
    private Navbar navbar;
    private Ftext frontText;
    private CustomButton checkButton;
    private JTextField txt_cid, txt_email;
    
    public MainWindow() {
        setTitle("Java Garage");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        navbar = new Navbar();
        frontText = new Ftext();
        
        setLayout(new BorderLayout());
        add(navbar.getPanel(), BorderLayout.NORTH);
        add(frontText.getPanel(), BorderLayout.CENTER);
        
        setVisible(true);
    }
    
    private Color hexToColor(String hex) {
        try {
            hex = hex.replace("#", "");
            return new Color(
                Integer.parseInt(hex.substring(0, 2), 16),
                Integer.parseInt(hex.substring(2, 4), 16),
                Integer.parseInt(hex.substring(4, 6), 16)
            );
        } catch (Exception e) {
            System.err.println("Invalid hex color: " + hex + ". Using default color (black).");
            return Color.BLACK;
        }
    }

    class Navbar {
        private JPanel panel;
        private JButton servicesButton;
        private JLabel logoLabel;
        private JButton inventoryButton; 
        private JButton homeButton;
        private Font navbarFont;
        
        public Navbar() {
            navbarFont = loadnavbarFont("src/project/BaiJamjuree-Regular.ttf", 20);
            
            panel = new JPanel();
            panel.setBackground(Color.RED);
            panel.setPreferredSize(new Dimension(0, 100));
            panel.setLayout(new FlowLayout(FlowLayout.RIGHT, 30, 0));

            try {
                ImageIcon logoIcon = new ImageIcon("logo.png");
                Image scaledImage = logoIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
                logoIcon = new ImageIcon(scaledImage);
                logoLabel = new JLabel(logoIcon);
                logoLabel.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 450));
            } catch (Exception e) {
                System.err.println("Error loading logo: " + e.getMessage());
                logoLabel = new JLabel("Logo");
            }

            logoLabel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    new MainWindow();
                    MainWindow.this.dispose();
                }
            });
            
            homeButton = new JButton("HOME");
            homeButton.setForeground(Color.WHITE);
            homeButton.setFont(navbarFont);
            homeButton.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 20));
            homeButton.setContentAreaFilled(false);
            homeButton.setFocusPainted(false);

            homeButton.addActionListener(e -> {
                new MainWindow();
                MainWindow.this.dispose();
            });
            
            inventoryButton = new JButton("INVENTORY");
            inventoryButton.setForeground(Color.WHITE);
            inventoryButton.setFont(navbarFont);
            inventoryButton.setBorder(BorderFactory.createEmptyBorder(10, 40, 0, 20));
            inventoryButton.setContentAreaFilled(false);
            inventoryButton.setFocusPainted(false);

            inventoryButton.addActionListener(e -> {
                new inventory();
                MainWindow.this.dispose();
            });
            
            servicesButton = new JButton("SERVICES");
            servicesButton.setForeground(Color.WHITE);
            servicesButton.setFont(navbarFont);
            servicesButton.setBorder(BorderFactory.createEmptyBorder(10, 40, 0, 30));
            servicesButton.setContentAreaFilled(false);
            servicesButton.setFocusPainted(false);
            
            servicesButton.addActionListener(e -> {
                new customerservice();
                MainWindow.this.dispose();
            });
            
            addHoverEffect(homeButton);
            addHoverEffect(inventoryButton);
            addHoverEffect(servicesButton);
            
            panel.add(logoLabel);
            panel.add(Box.createHorizontalStrut(300));
            panel.add(homeButton);
            panel.add(inventoryButton);
            panel.add(servicesButton);
        }
        
        private void addHoverEffect(JButton button) {
            button.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                }
                
                @Override
                public void mouseExited(MouseEvent e) {
                    button.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                }
            });
        }
        
        private Font loadnavbarFont(String fontFileName, float size) {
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
        
        public JPanel getPanel() {
            return panel;
        }
    }

    class Ftext {
        private JPanel panel;
        private JLabel textfront, lbl_customerID, lbl_email;
        private Font textFont, customerFont;
        
        public Ftext() {
            textFont = loadTextFont("src/project/Saved by Zero Rg.otf", 100);
            customerFont = loadTextFont("Arial", 16);
        
            panel = new JPanel();
            panel.setLayout(new GridBagLayout());
            panel.setBackground(Color.WHITE);
        
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.gridwidth = GridBagConstraints.REMAINDER;
            gbc.anchor = GridBagConstraints.CENTER;
            gbc.insets = new Insets(50, 0, 30, 0);
        
            textfront = new JLabel("<html><center>Java<br>Garage</center></html>", SwingConstants.CENTER);
            textfront.setFont(textFont);
            textfront.setForeground(hexToColor("#000000"));
            panel.add(textfront, gbc);
        
            JPanel inputPanel = new JPanel(new GridBagLayout());
            inputPanel.setBackground(Color.WHITE);
        
            GridBagConstraints lblGbc = new GridBagConstraints();
            lblGbc.gridx = 0;
            lblGbc.anchor = GridBagConstraints.WEST;
            lblGbc.insets = new Insets(10, 30, 5, 10);
        
            GridBagConstraints txtGbc = new GridBagConstraints();
            txtGbc.gridx = 0;
            txtGbc.fill = GridBagConstraints.HORIZONTAL;
            txtGbc.insets = new Insets(0, 10, 15, 10);
        
            lblGbc.gridy = 0;
            txtGbc.gridy = 1;
            lbl_email = new JLabel("Enter Email:");
            lbl_email.setFont(customerFont);
            lbl_email.setForeground(hexToColor("#000000"));
            inputPanel.add(lbl_email, lblGbc);
        
            txt_email = new JTextField(20);
            txt_email.setFont(new Font("Arial", Font.PLAIN, 17));
            txt_email.setForeground(hexToColor("#000000"));
            txt_email.setBorder(new RoundedBorder(25, hexToColor("#000000"), 1.0f));
            inputPanel.add(txt_email, txtGbc);
        
            lblGbc.gridy = 2;
            txtGbc.gridy = 3;
            lbl_customerID = new JLabel("Enter Customer ID:");
            lbl_customerID.setFont(customerFont);
            lbl_customerID.setForeground(hexToColor("#000000"));
            inputPanel.add(lbl_customerID, lblGbc);
        
            txt_cid = new JTextField(20);
            txt_cid.setFont(new Font("Arial", Font.PLAIN, 17));
            txt_cid.setForeground(hexToColor("#000000"));
            txt_cid.setBorder(new RoundedBorder(25, hexToColor("#000000"), 1.0f));
            inputPanel.add(txt_cid, txtGbc);
        
            GridBagConstraints btnGbc = new GridBagConstraints();
            btnGbc.gridx = 0;
            btnGbc.gridy = 4;
            btnGbc.insets = new Insets(20, 10, 10, 10);
            btnGbc.anchor = GridBagConstraints.CENTER;
        
            checkButton = new CustomButton("CHECK");
            customerCheckButton();
            inputPanel.add(checkButton, btnGbc);
        
            gbc.insets = new Insets(0, 0, 50, 0);
            panel.add(inputPanel, gbc);
        }
        
        public void customerCheckButton() {
            checkButton.setFont(new Font("Arial", Font.BOLD, 17));
            checkButton.setBackground(Color.RED);
            checkButton.setForeground(Color.WHITE);
            checkButton.setOpaque(false);
            checkButton.setContentAreaFilled(false);
            checkButton.setBorderPainted(false);
            checkButton.setFocusPainted(false);
            checkButton.setPreferredSize(new Dimension(100, 40));
        
            checkButton.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    checkButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
                    checkButton.setBackground(Color.decode("#960000"));
                    checkButton.setForeground(Color.WHITE);
                    checkButton.setBorderColor(Color.decode("#960000"));
                }
        
                @Override
                public void mouseExited(MouseEvent e) {
                    checkButton.setBackground(Color.RED);
                    checkButton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                    checkButton.setForeground(Color.WHITE);
                    checkButton.setBorderColor(Color.RED);
                }
            });
        
            checkButton.addActionListener(e -> {
                String cid = txt_cid.getText().trim();
                String email = txt_email.getText().trim();
        
                String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
                
                if (cid.isEmpty() || email.isEmpty()) {
                    JOptionPane.showMessageDialog(
                        MainWindow.this, 
                        "Please provide both Email and Customer ID to proceed.", 
                        "Missing Information", 
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                
                if (!email.matches(emailRegex)) {
                    JOptionPane.showMessageDialog(
                        MainWindow.this, 
                        "Please enter a valid email address.", 
                        "Invalid Email", 
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                
                int customerId;
                try {
                    customerId = Integer.parseInt(cid);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                        MainWindow.this, 
                        "Customer ID must be a valid number.", 
                        "Invalid Customer ID", 
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                
                DatabaseConnection dbHandler = new DatabaseConnection();
                try {
                    if (dbHandler.checkCustomer(customerId, email)) {

                        new riperlogs(customerId);
                        MainWindow.this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(
                            MainWindow.this, 
                            "Invalid Customer ID or Email. Please try again.", 
                            "Authentication Failed", 
                            JOptionPane.ERROR_MESSAGE
                        );
                    }
                } catch (SQLException ex) {
                    System.err.println("Database error: " + ex.getMessage());
                    JOptionPane.showMessageDialog(
                        MainWindow.this, 
                        "Error connecting to the database. Please try again later.", 
                        "Database Error", 
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            });
        }
        
        private Font loadTextFont(String fontFileName, float size) {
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
        
        public JPanel getPanel() {
            return panel;
        }
    }

    class CustomButton extends JButton {
        private Color borderColor = Color.RED;

        public CustomButton(String text) {
            super(text);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            super.paintComponent(g);
            g2.dispose();
        }

        @Override
        protected void paintBorder(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 25, 25);
            g2.dispose();
        }

        public void setBorderColor(Color color) {
            this.borderColor = color;
            repaint();
        }
    }

    class RoundedBorder extends AbstractBorder {
        private int radius;
        private Color borderColor;
        private float borderWidth;

        public RoundedBorder(int radius, Color borderColor, float borderWidth) {
            this.radius = radius;
            this.borderColor = borderColor;
            this.borderWidth = borderWidth;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(borderWidth));
            g2.drawRoundRect(
                    x + (int)(borderWidth / 2), y + (int)(borderWidth / 2), 
                    width - (int)borderWidth, height - (int)borderWidth, radius, radius);
            g2.setStroke(new BasicStroke(1.0f));
        }

        @Override   
        public Insets getBorderInsets(Component c) {
            int inset = radius / 2 + (int) Math.ceil(borderWidth);
            return new Insets(inset, inset, inset, inset);
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            int inset = radius / 2 + (int) Math.ceil(borderWidth);
            insets.left = insets.right = insets.top = insets.bottom = inset;
            return insets;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainWindow());
    }
}