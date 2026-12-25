package project;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.awt.Graphics2D;

class customerservice extends JFrame {
    private Navbar navbar;
    private Ftext frontText;

    public customerservice() {
        setTitle("Java Garage - Customer Service");
        setDefaultCloseOperation(this.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        navbar = new Navbar();
        frontText = new Ftext();

        setLayout(new BorderLayout());
        add(navbar.getPanel(), BorderLayout.NORTH);

        JPanel containerPanel = new JPanel(new GridBagLayout());
        containerPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        containerPanel.add(frontText.getPanel(), gbc);

        add(containerPanel, BorderLayout.CENTER);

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
        private JButton repairLogsButton;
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
                    customerservice.this.dispose();
                }
            });

            servicesButton = new JButton("SERVICES");
            servicesButton.setForeground(Color.WHITE);
            servicesButton.setFont(navbarFont);
            servicesButton.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 20));
            servicesButton.setContentAreaFilled(false);
            servicesButton.setFocusPainted(false);
            
            inventoryButton = new JButton("INVENTORY");
            inventoryButton.setForeground(Color.WHITE);
            inventoryButton.setFont(navbarFont);
            inventoryButton.setBorder(BorderFactory.createEmptyBorder(10, 40, 0, 20));
            inventoryButton.setContentAreaFilled(false);
            inventoryButton.setFocusPainted(false);
            
            repairLogsButton = new JButton("REPAIR LOGS");
            repairLogsButton.setForeground(Color.WHITE);
            repairLogsButton.setFont(navbarFont);
            repairLogsButton.setBorder(BorderFactory.createEmptyBorder(10, 40, 0, 30));
            repairLogsButton.setContentAreaFilled(false);
            repairLogsButton.setFocusPainted(false);
            
            servicesButton.addActionListener(e -> {
                new customerservice();
                dispose();
            });
            inventoryButton.addActionListener(e -> {
                new inventory();
                dispose();
            });
            repairLogsButton.addActionListener(e -> {
                new MainWindow();
                dispose();
            });
            
            addHoverEffect(servicesButton);
            addHoverEffect(inventoryButton);
            addHoverEffect(repairLogsButton);
            
            panel.add(logoLabel);
            panel.add(Box.createHorizontalStrut(300));
            panel.add(servicesButton);
            panel.add(inventoryButton);
            panel.add(repairLogsButton);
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
        private JLabel textfront;
        private Font textFont;
        private JPanel maintenancePanel, repairsPanel, upgradesPanel;
        private JLabel maintenanceLabel, maintenanceBullets, repairsLabel, repairsBullets, upgradesLabel, upgradesBullets;
        private JLabel aboutTitle, aboutContent;
        private Font sectionFont;
        private Font bullettext;
    
        private final int PANEL_WIDTH = 400;
        private final int PANEL_HEIGHT = 340;
        private final float BULLET_FONT_SIZE = 13f;
        private final int ABOUT_WIDTH = 1000;
        private final double LINE_HEIGHT = 1.3;
        private final double ABOUT_LINE_HEIGHT = 1.4;
        private final int BORDER_RADIUS = 70; // Adjust for desired roundness
    
        public Ftext() {
            textFont = loadTextFont("src/project/Saved by Zero Rg.otf", 55f);
            sectionFont = loadTextFont("src/project/Cocogoose-Pro-Darkmode-Italic-trial.ttf", 35f);
            bullettext = loadTextFont("src/project/Cocogoose-Pro-Ultralight-trial.ttf", BULLET_FONT_SIZE);
    
            panel = new JPanel();
            panel.setLayout(null);
            panel.setBackground(Color.WHITE);
            panel.setPreferredSize(new Dimension(1390, 660));
    
            // Services Title
            textfront = new JLabel("<html><center>SERVICES</center></html>", SwingConstants.CENTER);
            textfront.setFont(textFont);
            textfront.setForeground(Color.RED);
            textfront.setBounds(395, 0, 600, 60);
            panel.add(textfront);
    
            // Calculate even spacing for three panels
            int totalWidth = 1390; // Parent panel width
            int totalPanelWidth = 3 * PANEL_WIDTH; // 900 pixels
            int gap = 0; // Spacing between panels
            int x1 = (totalWidth - totalPanelWidth - 2 * gap) / 2; // Leftmost panel x-coordinate
            int x2 = x1 + PANEL_WIDTH + gap; // Middle panel x-coordinate
            int x3 = x2 + PANEL_WIDTH + gap; // Rightmost panel x-coordinate
            int yPosition = 80;
    
            // Maintenance Panel
            maintenancePanel = new JPanel(null) {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2d = (Graphics2D) g.create();
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.setColor(getBackground());
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), BORDER_RADIUS, BORDER_RADIUS);
                    g2d.dispose();
                }
            };
            maintenancePanel.setBounds(x1, yPosition, PANEL_WIDTH, PANEL_HEIGHT);
            maintenancePanel.setBackground(hexToColor("#960000"));
            maintenancePanel.setOpaque(false); // Allow custom painting
    
            maintenanceLabel = new JLabel("MAINTENANCE", SwingConstants.CENTER);
            maintenanceLabel.setFont(sectionFont);
            maintenanceLabel.setForeground(Color.WHITE);
            maintenanceLabel.setBounds(0, 30, PANEL_WIDTH, 40);
            maintenancePanel.add(maintenanceLabel);
    
            maintenanceBullets = new JLabel(
                "<html><div style='text-align: left; line-height: " + LINE_HEIGHT + "; width: 280px;'>" +
                "● Brake Fluid Change<br><br>" +
                "● Brake Cleaning<br><br>" +
                "● Brake Inspection<br><br>" +
                "● Clutch Adjustment<br><br>" +
                "● Camber Adjustment<br><br>" +
                "● Brake Adjustment<br><br>" +
                "● Brake Bleeding<br><br>" +
                "</div></html>",
                SwingConstants.LEFT
            );
            maintenanceBullets.setFont(bullettext);
            maintenanceBullets.setForeground(Color.WHITE);
            maintenanceBullets.setBounds(50, 90, PANEL_WIDTH - 20, 230);
            maintenancePanel.add(maintenanceBullets);
    
            panel.add(maintenancePanel);
    
            // Repairs Panel
            repairsPanel = new JPanel(null);
            repairsPanel.setBounds(x2, yPosition, PANEL_WIDTH, PANEL_HEIGHT); // Ensure same width
            repairsPanel.setBackground(Color.WHITE);
    
            repairsLabel = new JLabel("REPAIRS", SwingConstants.CENTER);
            repairsLabel.setFont(sectionFont);
            repairsLabel.setForeground(hexToColor("#960000"));
            repairsLabel.setBounds(0, 30, PANEL_WIDTH, 40);
            repairsPanel.add(repairsLabel);
    
            repairsBullets = new JLabel(
                "<html><div style='text-align: left; line-height: " + LINE_HEIGHT + "; width: 280px;'>" +
                "● Brake Pads Replacement<br><br>" +
                "● Shock Absorber Restoration<br><br>" +
                "● Brake Rotor Replacement<br><br>" +
                "● Tire Replacement<br><br>" +
                "</div></html>",
                SwingConstants.LEFT
            );
            repairsBullets.setFont(bullettext);
            repairsBullets.setForeground(Color.BLACK);
            repairsBullets.setBounds(50, 90, PANEL_WIDTH - 20, 190);
            repairsPanel.add(repairsBullets);
    
            panel.add(repairsPanel);
    
            // Upgrades Panel
            upgradesPanel = new JPanel(null) {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2d = (Graphics2D) g.create();
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.setColor(getBackground());
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), BORDER_RADIUS, BORDER_RADIUS);
                    g2d.dispose();
                }
            };
            upgradesPanel.setBounds(x3, yPosition, PANEL_WIDTH, PANEL_HEIGHT);
            upgradesPanel.setBackground(hexToColor("#960000"));
            upgradesPanel.setOpaque(false); // Allow custom painting
    
            upgradesLabel = new JLabel("UPGRADES", SwingConstants.CENTER);
            upgradesLabel.setFont(sectionFont);
            upgradesLabel.setForeground(Color.WHITE);
            upgradesLabel.setBounds(0, 30, PANEL_WIDTH, 40);
            upgradesPanel.add(upgradesLabel);
    
            upgradesBullets = new JLabel(
                "<html><div style='text-align: left; line-height: " + LINE_HEIGHT + "; width: 280px;'>" +
                "● Strut Bar Installation<br><br>" +
                "● Lowering Suspension Installation<br><br>" +
                "● Chassis Stiffening<br><br>" +
                "● Polyurethane Bushings Fabrication<br><br>" +
                "</div></html>",
                SwingConstants.LEFT
            );
            upgradesBullets.setFont(bullettext);
            upgradesBullets.setForeground(Color.WHITE);
            upgradesBullets.setBounds(50, 90, PANEL_WIDTH - 20, 190);
            upgradesPanel.add(upgradesBullets);
    
            panel.add(upgradesPanel);
    
            // Separator
            JLabel separator = new JLabel();
            separator.setOpaque(true);
            separator.setBackground(Color.GRAY);
            separator.setBounds(180, 434, 1020, 1);
            //panel.add(separator);
    
            // About Title
            JPanel aboutTitlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
            aboutTitlePanel.setOpaque(false);
            aboutTitlePanel.setBounds(0, 445, 1390, 55);
            aboutTitle = new JLabel("ABOUT US", SwingConstants.CENTER);
            aboutTitle.setFont(textFont);
            aboutTitle.setForeground(Color.RED);
            aboutTitlePanel.add(aboutTitle);
            panel.add(aboutTitlePanel);
    
            // About Content
            aboutContent = new JLabel(
                "<html><div style='text-align: center; line-height: " + ABOUT_LINE_HEIGHT + ";'>" +
                "JavaGarage transforms automotive care with a secure, innovative platform for managing repair histories, real-time updates,<br><br>" +
                "and expert diagnostics. Offering authenticated access, automated parts tracking, and detailed engine insights with pricing, we<br><br>" +
                "streamline vehicle maintenance. By replacing paper records with eco-friendly digital solutions, JavaGarage ensures transparency,<br><br>" +
                "efficiency, and sustainability in every service."+
                "</div></html>"
            );
            aboutContent.setFont(bullettext);
            aboutContent.setBounds(195, 520, ABOUT_WIDTH, 120);
            panel.add(aboutContent);

            // Separator
            JLabel separator2 = new JLabel();
            separator2.setOpaque(true);
            separator2.setBackground(Color.GRAY);
            separator2.setBounds(180, 650, 1020, 1);
            //panel.add(separator2);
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
    
        public JPanel getPanel() {
            return panel;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new customerservice());
    }
}
