package project;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.sql.*;
import java.util.UUID;

public class adminrepairrecord extends JFrame {
    private Navbar navbar;
    private DatabaseConnection dbConnection;

    class Navbar {
        private JPanel panel;
        private JButton dashboardButton;
        private JButton customersButton;
        private JButton repairRecordButton;
        private JButton repairLogsButton;
        private JButton inventoryButton;
        private JButton adminButton;
        private Font navbarFont;
        private Font adminFont;

        public Navbar() {
            navbarFont = loadNavbarFont("src/project/navbarfont.otf", 18);
            adminFont = loadNavbarFont("src/project/Cocogoose-Pro-Darkmode-Italic-trial.ttf", 35);

            panel = new JPanel();
            panel.setBackground(Color.decode("#16171f"));
            panel.setPreferredSize(new Dimension(0, 100));
            panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));

            adminButton = new JButton("ADMIN");
            adminButton.setForeground(Color.WHITE);
            adminButton.setFont(adminFont);
            adminButton.setBorder(BorderFactory.createEmptyBorder(25, 100, 10, 20));
            adminButton.setContentAreaFilled(false);
            adminButton.setFocusPainted(false);
            adminButton.setAlignmentY(Component.CENTER_ALIGNMENT);

            dashboardButton = new JButton("DASHBOARD");
            dashboardButton.setForeground(Color.WHITE);
            dashboardButton.setFont(navbarFont);
            dashboardButton.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 40));
            dashboardButton.setContentAreaFilled(false);
            dashboardButton.setFocusPainted(false);

            customersButton = new JButton("CUSTOMERS");
            customersButton.setForeground(Color.WHITE);
            customersButton.setFont(navbarFont);
            customersButton.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
            customersButton.setContentAreaFilled(false);
            dashboardButton.setFocusPainted(false);

            repairRecordButton = new JButton("REPAIR RECORD");
            repairRecordButton.setForeground(Color.WHITE);
            repairRecordButton.setFont(navbarFont);
            repairRecordButton.setBorder(BorderFactory.createEmptyBorder(10, 40, 0, 0));
            repairRecordButton.setContentAreaFilled(false);
            repairRecordButton.setFocusPainted(false);

            repairLogsButton = new JButton("REPAIR LOGS");
            repairLogsButton.setForeground(Color.WHITE);
            repairLogsButton.setFont(navbarFont);
            repairLogsButton.setBorder(BorderFactory.createEmptyBorder(10, 40, 0, 30));
            repairLogsButton.setContentAreaFilled(false);
            repairLogsButton.setFocusPainted(false);

            inventoryButton = new JButton("INVENTORY");
            inventoryButton.setForeground(Color.WHITE);
            inventoryButton.setFont(navbarFont);
            inventoryButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 0, 50));
            inventoryButton.setContentAreaFilled(false);
            inventoryButton.setFocusPainted(false);

            dashboardButton.setAlignmentY(Component.CENTER_ALIGNMENT);
            customersButton.setAlignmentY(Component.CENTER_ALIGNMENT);
            repairRecordButton.setAlignmentY(Component.CENTER_ALIGNMENT);
            repairLogsButton.setAlignmentY(Component.CENTER_ALIGNMENT);
            inventoryButton.setAlignmentY(Component.CENTER_ALIGNMENT);

            panel.add(Box.createHorizontalStrut(20));
            panel.add(adminButton);
            panel.add(Box.createHorizontalGlue());
            panel.add(dashboardButton);
            panel.add(customersButton);
            panel.add(repairRecordButton);
            panel.add(repairLogsButton);
            panel.add(inventoryButton);
            panel.add(Box.createHorizontalStrut(20));

            adminButton.addActionListener(e -> handleNavButtonClick("ADMIN"));
            dashboardButton.addActionListener(e -> handleNavButtonClick("DASHBOARD"));
            customersButton.addActionListener(e -> handleNavButtonClick("CUSTOMERS"));
            repairRecordButton.addActionListener(e -> handleNavButtonClick("REPAIR RECORD"));
            repairLogsButton.addActionListener(e -> handleNavButtonClick("REPAIR LOGS"));
            inventoryButton.addActionListener(e -> handleNavButtonClick("INVENTORY"));

            addHoverEffect(adminButton);
            addHoverEffect(dashboardButton);
            addHoverEffect(customersButton);
            addHoverEffect(repairRecordButton);
            addHoverEffect(repairLogsButton);
            addHoverEffect(inventoryButton);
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

        private void handleNavButtonClick(String buttonText) {
            switch (buttonText) {
                case "DASHBOARD":
                    SwingUtilities.invokeLater(() -> {
                        new dashboardadmin();
                        adminrepairrecord.this.dispose();
                    });
                    break;
                case "CUSTOMERS":
                    SwingUtilities.invokeLater(() -> {
                        new admincustomers();
                        adminrepairrecord.this.dispose();
                    });
                    break;
                case "REPAIR RECORD":
                    SwingUtilities.invokeLater(() -> {
                        new adminrepairrecord();
                        adminrepairrecord.this.dispose();
                    });
                    break;
                case "REPAIR LOGS":
                    SwingUtilities.invokeLater(() -> {
                        new repairlogsadmin();
                        adminrepairrecord.this.dispose();
                    });
                    break;
                case "INVENTORY":
                    SwingUtilities.invokeLater(() -> {
                        new AdminInventory();
                        adminrepairrecord.this.dispose();
                    });
                    break;
            }
        }

        public JPanel getPanel() {
            return panel;
        }
    }

    class RoundedBorder extends AbstractBorder {
        private int radius;
        private Color borderColor;
        private float borderThickness;

        public RoundedBorder(int radius, Color borderColor, float borderThickness) {
            this.radius = radius;
            this.borderColor = borderColor;
            this.borderThickness = borderThickness;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            RoundRectangle2D round = new RoundRectangle2D.Float(
                x + borderThickness / 2,
                y + borderThickness / 2,
                width - borderThickness,
                height - borderThickness,
                radius,
                radius
            );
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(borderThickness));
            g2.draw(round);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(radius / 2, radius / 2, radius / 2, radius / 2);
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.left = insets.right = insets.top = insets.bottom = radius / 2;
            return insets;
        }
    }

    public adminrepairrecord() {
        setTitle("Customer Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        dbConnection = new DatabaseConnection();
        navbar = new Navbar();
        add(navbar.getPanel(), BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.NONE;

        Font panelFont = loadPanelFont("src/project/Saved by Zero Rg.otf", 55);
        JLabel titleLabel = new JLabel("REPAIR RECORD");
        titleLabel.setFont(panelFont);
        titleLabel.setForeground(Color.BLACK);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(30, 15, 15, 15);
        contentPanel.add(titleLabel, gbc);

        JSeparator separator = new JSeparator(SwingConstants.HORIZONTAL);
        separator.setForeground(new Color(200, 200, 200));
        separator.setPreferredSize(new Dimension(600, 1));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 50, 20, 50);
        contentPanel.add(separator, gbc);

        gbc.fill = GridBagConstraints.NONE;
        gbc.insets = new Insets(15, 15, 15, 15);

        JPanel namePhonePanel = new JPanel(new GridBagLayout());
        namePhonePanel.setBackground(contentPanel.getBackground());
        GridBagConstraints subGbc = new GridBagConstraints();
        subGbc.insets = new Insets(5, 20, 5, 20);

        Font fieldFont = new Font("Arial", Font.PLAIN, 14);

        JLabel nameLabel = new JLabel("Name");
        nameLabel.setFont(fieldFont);
        subGbc.gridx = 0;
        subGbc.gridy = 0;
        subGbc.anchor = GridBagConstraints.WEST;
        namePhonePanel.add(nameLabel, subGbc);

        JTextField nameField = new JTextField(20);
        nameField.setFont(fieldFont);
        nameField.setPreferredSize(new Dimension(350, 40));
        nameField.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
        subGbc.gridx = 0;
        subGbc.gridy = 1;
        namePhonePanel.add(nameField, subGbc);

        JLabel phoneLabel = new JLabel("Phone Number");
        phoneLabel.setFont(fieldFont);
        subGbc.gridx = 1;
        subGbc.gridy = 0;
        subGbc.anchor = GridBagConstraints.WEST;
        namePhonePanel.add(phoneLabel, subGbc);

        JTextField phoneField = new JTextField(20);
        phoneField.setFont(fieldFont);
        phoneField.setPreferredSize(new Dimension(350, 40));
        phoneField.setBorder(new RoundedBorder(10, Color.BLACK, 1f));

        AbstractDocument doc = (AbstractDocument) phoneField.getDocument();
        doc.setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(DocumentFilter.FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                if (string == null) return;
                if (string.matches("\\d*")) {
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(DocumentFilter.FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                if (text == null) return;
                if (text.matches("\\d*")) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }
        });

        subGbc.gridx = 1;
        subGbc.gridy = 1;
        namePhonePanel.add(phoneField, subGbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        contentPanel.add(namePhonePanel, gbc);

        JPanel emailModelPanel = new JPanel(new GridBagLayout());
        emailModelPanel.setBackground(contentPanel.getBackground());
        subGbc.insets = new Insets(5, 20, 5, 20);

        JLabel emailLabel = new JLabel("Email");
        emailLabel.setFont(fieldFont);
        subGbc.gridx = 0;
        subGbc.gridy = 0;
        subGbc.anchor = GridBagConstraints.WEST;
        emailModelPanel.add(emailLabel, subGbc);

        JTextField emailField = new JTextField(20);
        emailField.setFont(fieldFont);
        emailField.setPreferredSize(new Dimension(350, 40));
        emailField.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
        subGbc.gridx = 0;
        subGbc.gridy = 1;
        emailModelPanel.add(emailField, subGbc);

        JLabel carBrandLabel = new JLabel("Car Brand");
        carBrandLabel.setFont(fieldFont);
        subGbc.gridx = 1;
        subGbc.gridy = 0;
        subGbc.anchor = GridBagConstraints.WEST;
        emailModelPanel.add(carBrandLabel, subGbc);

        JTextField carBrandField = new JTextField(20);
        carBrandField.setFont(fieldFont);
        carBrandField.setPreferredSize(new Dimension(350, 40));
        carBrandField.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
        subGbc.gridx = 1;
        subGbc.gridy = 1;
        emailModelPanel.add(carBrandField, subGbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        contentPanel.add(emailModelPanel, gbc);

        JPanel statusBrandPanel = new JPanel(new GridBagLayout());
        statusBrandPanel.setBackground(contentPanel.getBackground());
        subGbc.insets = new Insets(5, 20, 5, 20);

        JLabel modelLabel = new JLabel("Model");
        modelLabel.setFont(fieldFont);
        subGbc.gridx = 0;
        subGbc.gridy = 0;
        subGbc.anchor = GridBagConstraints.WEST;
        statusBrandPanel.add(modelLabel, subGbc);

        JTextField modelField = new JTextField(20);
        modelField.setFont(fieldFont);
        modelField.setPreferredSize(new Dimension(351, 40));
        modelField.setBorder(new RoundedBorder(9, Color.BLACK, 1f));
        subGbc.gridx = 0;
        subGbc.gridy = 1;
        statusBrandPanel.add(modelField, subGbc);

        JLabel repairStatusLabel = new JLabel("Repair Status");
        repairStatusLabel.setFont(fieldFont);
        subGbc.gridx = 1;
        subGbc.gridy = 0;
        subGbc.anchor = GridBagConstraints.WEST;
        statusBrandPanel.add(repairStatusLabel, subGbc);

        String[] repairStatuses = {"", "In Progress", "Completed", "Pending"};
        JComboBox<String> repairStatusCombo = new JComboBox<>(repairStatuses);
        repairStatusCombo.setFont(fieldFont);
        repairStatusCombo.setPreferredSize(new Dimension(230, 40));
        repairStatusCombo.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
        repairStatusCombo.setBackground(Color.WHITE);
        repairStatusCombo.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton arrowButton = new JButton() {
                    @Override
                    public void paintComponent(Graphics g) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(Color.BLACK);
                        int[] xPoints = {getWidth() / 2 - 5, getWidth() / 2 + 5, getWidth() / 2};
                        int[] yPoints = {getHeight() / 2 - 2, getHeight() / 2 - 2, getHeight() / 2 + 5};
                        g2.fillPolygon(xPoints, yPoints, 3);
                        g2.dispose();
                    }

                    @Override
                    public Dimension getPreferredSize() {
                        return new Dimension(20, 20);
                    }
                };
                arrowButton.setOpaque(false);
                arrowButton.setContentAreaFilled(false);
                arrowButton.setBorderPainted(false);
                return arrowButton;
            }
        });
        subGbc.gridx = 1;
        subGbc.gridy = 1;
        statusBrandPanel.add(repairStatusCombo, subGbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        contentPanel.add(statusBrandPanel, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 0));
        buttonPanel.setBackground(contentPanel.getBackground());

        Color buttonColor = Color.BLACK;
        Color buttonHoverColor = Color.decode("#960000");
        Color buttonTextColor = Color.WHITE;

        JButton addRecordButton = new JButton("ADD RECORD");
        JButton checkRecordButton = new JButton("REPAIR DETAILS");

        JButton[] buttons = {addRecordButton, checkRecordButton};
        for (JButton button : buttons) {
            button.setBackground(buttonColor);
            button.setForeground(buttonTextColor);
            button.setFont(new Font("Arial", Font.BOLD, 15));
            button.setFocusPainted(false);
            button.setContentAreaFilled(false);
            button.setBorder(new RoundedBorder(30, Color.decode("#960000"), 2));
            button.setPreferredSize(new Dimension(230, 40));
            button.setOpaque(false);

            button.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
                @Override
                protected void paintButtonPressed(Graphics g, AbstractButton b) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    RoundRectangle2D shape = new RoundRectangle2D.Float(
                        1, 1, b.getWidth() - 2, b.getHeight() - 2, 30, 30
                    );
                    g2.setColor(b.getBackground());
                    g2.fill(shape);
                    g2.dispose();
                }

                @Override
                public void paint(Graphics g, JComponent c) {
                    AbstractButton b = (AbstractButton) c;
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    RoundRectangle2D shape = new RoundRectangle2D.Float(
                        1, 1, c.getWidth() - 2, c.getHeight() - 2, 30, 30
                    );
                    g2.setColor(b.getBackground());
                    g2.fill(shape);
                    g2.dispose();
                    super.paint(g, c);
                }
            });

            button.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    button.setBackground(buttonHoverColor);
                    button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    button.setBackground(buttonColor);
                    button.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                }
            });
        }

        // Bind Enter key to addRecordButton
        InputMap inputMap = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getRootPane().getActionMap();
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "addRecordAction");
        actionMap.put("addRecordAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addRecordButton.doClick(); // Simulate button click when Enter is pressed
            }
        });

        buttonPanel.add(addRecordButton);
        buttonPanel.add(checkRecordButton);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(30, 15, 15, 15);
        contentPanel.add(buttonPanel, gbc);

        ActionListener recordActionListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == addRecordButton) {
                    // Validate input fields
                    if (nameField.getText().trim().isEmpty() ||
                        phoneField.getText().trim().isEmpty() ||
                        emailField.getText().trim().isEmpty() ||
                        carBrandField.getText().trim().isEmpty() ||
                        modelField.getText().trim().isEmpty() ||
                        repairStatusCombo.getSelectedIndex() == 0) {
                        JOptionPane.showMessageDialog(adminrepairrecord.this, 
                            "Please fill all the fields!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    try {
                        // Insert customer if not exists
                        int dbCustomerId = insertCustomer(
                            nameField.getText().trim(),
                            emailField.getText().trim(),
                            phoneField.getText().trim()
                        );

                        // Insert repair log and get generated RepairLogsID
                        int repairLogsId = insertRepairLog(
                            dbCustomerId,
                            carBrandField.getText().trim(),
                            modelField.getText().trim(),
                            repairStatusCombo.getSelectedItem().toString()
                        );

                        // Clear fields
                        nameField.setText("");
                        phoneField.setText("");
                        emailField.setText("");
                        carBrandField.setText("");
                        modelField.setText("");
                        repairStatusCombo.setSelectedIndex(0);

                        // Show success message with actual CustomerID
                        String message = "Record added successfully!\n" +
                                "Customer ID: " + dbCustomerId + "\n" +
                                "Repair Log ID: " + repairLogsId;
                        JOptionPane.showMessageDialog(adminrepairrecord.this, 
                            message, "Success", JOptionPane.INFORMATION_MESSAGE);

                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(adminrepairrecord.this,
                            "Database error: " + ex.getMessage(), 
                            "Error", JOptionPane.ERROR_MESSAGE);
                        ex.printStackTrace();
                    }
                } else if (e.getSource() == checkRecordButton) {
                    // Directly navigate to adminrepairdetails
                    SwingUtilities.invokeLater(() -> {
                        new adminrepairdetails();
                        adminrepairrecord.this.dispose();
                    });
                }
            }
        };

        addRecordButton.addActionListener(recordActionListener);
        checkRecordButton.addActionListener(recordActionListener);

        add(contentPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    private int insertCustomer(String name, String email, String phone) throws SQLException {
        String checkQuery = "SELECT CustomerID FROM Tbl_Customers WHERE Email = ?";
        String insertQuery = "INSERT INTO Tbl_Customers (FullName, Email, PhoneNumber) VALUES (?, ?, ?)";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkQuery)) {
            
            checkStmt.setString(1, email);
            ResultSet rs = checkStmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("CustomerID");
            }
            
            try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery, 
                Statement.RETURN_GENERATED_KEYS)) {
                insertStmt.setString(1, name);
                insertStmt.setString(2, email);
                insertStmt.setString(3, phone);
                insertStmt.executeUpdate();
                
                ResultSet generatedKeys = insertStmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                }
                throw new SQLException("Failed to get generated customer ID");
            }
        }
    }

    private int insertRepairLog(int customerId, String carBrand, String model, 
            String status) throws SQLException {
        String query = "INSERT INTO Tbl_RepairLogs (CustomerID, CarBrand, Model, Status) " +
                      "VALUES (?, ?, ?, ?)";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, customerId);
            stmt.setString(2, carBrand);
            stmt.setString(3, model);
            stmt.setString(4, status);
            stmt.executeUpdate();
            
            ResultSet generatedKeys = stmt.getGeneratedKeys();
            if (generatedKeys.next()) {
                return generatedKeys.getInt(1);
            }
            throw new SQLException("Failed to get generated RepairLogsID");
        }
    }

    private int getCustomerIdByEmail(String email) throws SQLException {
        String query = "SELECT CustomerID FROM Tbl_Customers WHERE Email = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("CustomerID");
            }
            return -1;
        }
    }

    private ResultSet checkRepairLog(int customerId) throws SQLException {
        String query = "SELECT RepairLogsID FROM Tbl_RepairLogs WHERE CustomerID = ?";
        
        Connection conn = dbConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(query);
        stmt.setInt(1, customerId);
        return stmt.executeQuery();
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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new adminrepairrecord());
    }
}