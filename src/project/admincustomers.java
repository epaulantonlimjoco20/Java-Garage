package project;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.table.*;
import javax.swing.text.*;

public class admincustomers extends JFrame {
    private Navbar navbar;
    private DefaultTableModel model;
    private JTextField idField, nameField, phoneField, emailField;
    private JLabel countValueLabel;
    private Font panelFont;
    private JPanel mainPanel;
    private DatabaseConnection dbConnection;

    public admincustomers() {
        setTitle("Customer Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // Initialize database connection
        dbConnection = new DatabaseConnection();

        navbar = new Navbar();
        mainPanel = createMainPanel();

        setLayout(new BorderLayout());
        add(navbar.getPanel(), BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);

        // Load initial data from database
        loadTableData();

        // Add window listener to ensure proper cleanup
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                // No need to close connection explicitly as DatabaseConnection manages it
            }
        });
    }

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
            customersButton.setFocusPainted(false);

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

        public JPanel getPanel() {
            return panel;
        }

        private void handleNavButtonClick(String buttonText) {
            switch (buttonText) {
                case "DASHBOARD":
                    SwingUtilities.invokeLater(() -> {
                        new dashboardadmin();
                        admincustomers.this.dispose();
                    });
                    break;
                case "CUSTOMERS":
                    break;
                case "REPAIR RECORD":
                    SwingUtilities.invokeLater(() -> {
                        new adminrepairrecord();
                        admincustomers.this.dispose();
                    });
                    break;
                case "REPAIR LOGS":
                    SwingUtilities.invokeLater(() -> {
                        new repairlogsadmin();
                        admincustomers.this.dispose();
                    });
                    break;
                case "INVENTORY":
                    SwingUtilities.invokeLater(() -> {
                        new AdminInventory();
                        admincustomers.this.dispose();
                    });
                    break;
            }
        }
    }

    private JPanel createMainPanel() {
        panelFont = loadPanelFont("src/project/Saved by Zero Rg.otf", 55);

        mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        titlePanel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel("CUSTOMERS");
        titleLabel.setFont(panelFont);
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        titlePanel.add(titleLabel);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 15, 20));
        formPanel.setPreferredSize(new Dimension(250, 500));

        Font fieldFont = new Font("Arial", Font.PLAIN, 14);
        Color buttonColor = Color.BLACK;
        Color buttonHoverColor = Color.decode("#960000");
        Color buttonTextColor = Color.WHITE;

        // Customer Name
        JLabel nameLabel = new JLabel("Customer Name");
        nameLabel.setFont(fieldFont);
        nameField = new JTextField(15);
        nameField.setFont(fieldFont);
        nameField.setPreferredSize(new Dimension(100, 30));
        nameField.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
        // Add DocumentFilter for valid name input
        ((AbstractDocument) nameField.getDocument()).setDocumentFilter(new NameDocumentFilter());
        // Initialize search timer
        Timer nameSearchTimer = new Timer(150, e -> searchByName());
        nameSearchTimer.setRepeats(false);
        // Add KeyListener for nameField
        nameField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                int keyCode = e.getKeyCode();
                if (isInputKey(keyCode)) {
                    if (nameSearchTimer.isRunning()) {
                        nameSearchTimer.restart();
                    } else {
                        nameSearchTimer.start();
                    }
                }
            }

            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    nameSearchTimer.stop();
                    searchByName();
                    updateCustomer(); // Preserve existing behavior
                }
            }
        });
        JPanel namePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        namePanel.setBackground(Color.WHITE);
        namePanel.add(nameLabel);
        namePanel.add(nameField);

        // Phone Number
        JLabel phoneLabel = new JLabel("Phone Number");
        phoneLabel.setFont(fieldFont);
        phoneField = new JTextField(15);
        phoneField.setFont(fieldFont);
        phoneField.setPreferredSize(new Dimension(100, 30));
        phoneField.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
        ((AbstractDocument) phoneField.getDocument()).setDocumentFilter(new DocumentFilter() {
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
        phoneField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    updateCustomer();
                }
            }
        });
        JPanel phonePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        phonePanel.setBackground(Color.WHITE);
        phonePanel.add(phoneLabel);
        phonePanel.add(phoneField);

        // Email
        JLabel emailLabel = new JLabel("Email");
        emailLabel.setFont(fieldFont);
        emailField = new JTextField(15);
        emailField.setFont(fieldFont);
        emailField.setPreferredSize(new Dimension(100, 30));
        emailField.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
        emailField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    updateCustomer();
                }
            }
        });
        JPanel emailPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        emailPanel.setBackground(Color.WHITE);
        emailPanel.add(emailLabel);
        emailPanel.add(emailField);

        // Customer ID
        JLabel idLabel = new JLabel("Customer ID");
        idLabel.setFont(fieldFont);
        idField = new JTextField(15);
        idField.setFont(fieldFont);
        idField.setPreferredSize(new Dimension(100, 30));
        idField.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
        ((AbstractDocument) idField.getDocument()).setDocumentFilter(new NumericDocumentFilter());
        idField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    checkCustomer();
                }
            }
        });
        JPanel idPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        idPanel.setBackground(Color.WHITE);
        idPanel.add(idLabel);
        idPanel.add(idField);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 10));
        buttonPanel.setPreferredSize(new Dimension(115, 0));

        JButton updateButton = new JButton("UPDATE");
        JButton deleteButton = new JButton("DELETE");
        JButton checkButton = new JButton("CHECK");
        JButton refreshButton = new JButton("REFRESH");

        JButton[] buttons = {updateButton, deleteButton, checkButton, refreshButton};
        for (JButton button : buttons) {
            button.setBackground(buttonColor);
            button.setForeground(buttonTextColor);
            button.setFont(new Font("Arial", Font.BOLD, 15));
            button.setFocusPainted(false);
            button.setContentAreaFilled(false);
            button.setBorder(new RoundedBorder(30, Color.decode("#960000"), 2));
            button.setPreferredSize(new Dimension(105, 50));
            button.setMaximumSize(new Dimension(105, 50));
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            addButtonHoverEffect(button);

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
        }

        buttonPanel.add(Box.createVerticalGlue());
        buttonPanel.add(updateButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        buttonPanel.add(deleteButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        buttonPanel.add(checkButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        buttonPanel.add(refreshButton);
        buttonPanel.add(Box.createVerticalGlue());

        formPanel.add(Box.createVerticalGlue());
        formPanel.add(namePanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        formPanel.add(phonePanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        formPanel.add(emailPanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        formPanel.add(idPanel);
        formPanel.add(Box.createVerticalGlue());

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.X_AXIS));
        leftPanel.setBackground(Color.WHITE);
        leftPanel.add(formPanel);
        leftPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        leftPanel.add(buttonPanel);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);

        String[] columnNames = {"CUSTOMER ID", "CUSTOMER NAME", "PHONE NUMBER", "EMAIL"};
        model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable customersTable = new JTable(model);
        customizeTable(customersTable);

        JScrollPane tableScrollPane = new JScrollPane(customersTable);
        tableScrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 30));
        tableScrollPane.setBackground(Color.WHITE);
        tableScrollPane.getViewport().setBackground(Color.WHITE);
        tableScrollPane.setPreferredSize(new Dimension(800, 600));

        tablePanel.add(tableScrollPane, BorderLayout.CENTER);

        JPanel countPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        countPanel.setBackground(Color.WHITE);

        JLabel countLabel = new JLabel("Customer Count: ");
        countLabel.setFont(new Font("Arial", Font.BOLD, 14));

        countValueLabel = new JLabel("0");
        countValueLabel.setFont(new Font("Arial", Font.BOLD, 14));
        countValueLabel.setForeground(Color.decode("#000080"));

        countPanel.add(countLabel);
        countPanel.add(countValueLabel);

        tablePanel.add(countPanel, BorderLayout.SOUTH);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.X_AXIS));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.add(leftPanel);
        contentPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        contentPanel.add(tablePanel);

        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        checkButton.addActionListener(e -> checkCustomer());
        refreshButton.addActionListener(e -> refreshTable());
        updateButton.addActionListener(e -> updateCustomer());
        deleteButton.addActionListener(e -> deleteCustomer());

        customersTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && customersTable.getSelectedRow() != -1) {
                int row = customersTable.getSelectedRow();
                idField.setText(String.valueOf(customersTable.getValueAt(row, 0)));
                nameField.setText(String.valueOf(customersTable.getValueAt(row, 1)));
                phoneField.setText(String.valueOf(customersTable.getValueAt(row, 2)));
                emailField.setText(String.valueOf(customersTable.getValueAt(row, 3)));
            }
        });

        return mainPanel;
    }

    // Helper method to check if a key is relevant for input
    private boolean isInputKey(int keyCode) {
        return (keyCode >= KeyEvent.VK_0 && keyCode <= KeyEvent.VK_9) ||
               (keyCode >= KeyEvent.VK_A && keyCode <= KeyEvent.VK_Z) ||
               keyCode == KeyEvent.VK_BACK_SPACE ||
               keyCode == KeyEvent.VK_DELETE ||
               keyCode == KeyEvent.VK_SPACE ||
               keyCode == KeyEvent.VK_MINUS ||
               keyCode == KeyEvent.VK_QUOTE; // For apostrophes
    }

    // DocumentFilter for valid name input
    class NameDocumentFilter extends DocumentFilter {
        @Override
        public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
                throws BadLocationException {
            if (string != null && string.matches("[a-zA-Z\\s'-]*")) {
                super.insertString(fb, offset, string, attr);
            }
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                throws BadLocationException {
            if (text != null && text.matches("[a-zA-Z\\s'-]*")) {
                super.replace(fb, offset, length, text, attrs);
            }
        }
    }

    // DocumentFilter for numeric input
    class NumericDocumentFilter extends DocumentFilter {
        @Override
        public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
                throws BadLocationException {
            if (string != null && string.matches("\\d*")) {
                super.insertString(fb, offset, string, attr);
            }
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                throws BadLocationException {
            if (text != null && text.matches("\\d*")) {
                super.replace(fb, offset, length, text, attrs);
            }
        }
    }

    private void searchByName() {
        String name = nameField.getText().trim();
        model.setRowCount(0); // Clear existing rows

        // Only clear other fields if a new search is initiated with valid input
        if (!name.isEmpty() && model.getRowCount() > 0) {
            idField.setText("");
            phoneField.setText("");
            emailField.setText("");
        }

        if (name.isEmpty()) {
            loadTableData(); // Reload all data if name field is empty
            return;
        }

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "SELECT CustomerID, FullName, PhoneNumber, Email FROM Tbl_Customers " +
                 "WHERE UPPER(FullName) LIKE UPPER(?)")) {
            pstmt.setString(1, "%" + name + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("CustomerID"),
                    rs.getString("FullName"),
                    rs.getString("PhoneNumber"),
                    rs.getString("Email")
                });
            }

            countValueLabel.setText(String.valueOf(model.getRowCount()));

            // If exactly one result is found, populate fields
            if (model.getRowCount() == 1) {
                idField.setText(String.valueOf(model.getValueAt(0, 0)));
                nameField.setText(String.valueOf(model.getValueAt(0, 1)));
                phoneField.setText(String.valueOf(model.getValueAt(0, 2)));
                emailField.setText(String.valueOf(model.getValueAt(0, 3)));
            } else if (model.getRowCount() == 0) {
                idField.setText("");
                phoneField.setText("");
                emailField.setText("");
                JOptionPane pane = new JOptionPane(
                    String.format("No customer found with name containing '%s'.", name),
                    JOptionPane.INFORMATION_MESSAGE
                );
                JDialog dialog = pane.createDialog(mainPanel, "Not Found");
                dialog.setModal(false);
                dialog.setVisible(true);
                Timer timer = new Timer(1000, event -> {
                    if (dialog.isVisible()) {
                        dialog.setVisible(false);
                        dialog.dispose();
                    }
                });
                timer.setRepeats(false);
                timer.start();
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(mainPanel, "Error searching customer: " + e.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadTableData() {
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("SELECT CustomerID, FullName, PhoneNumber, Email FROM Tbl_Customers");
             ResultSet rs = pstmt.executeQuery()) {
            model.setRowCount(0); // Clear existing rows
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("CustomerID"),
                    rs.getString("FullName"),
                    rs.getString("PhoneNumber"),
                    rs.getString("Email")
                });
            }
            countValueLabel.setText(String.valueOf(model.getRowCount()));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(mainPanel, "Error loading data: " + e.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void checkCustomer() {
        String id = idField.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Customer ID.", "Error",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("SELECT CustomerID, FullName, PhoneNumber, Email FROM Tbl_Customers WHERE CustomerID = ?")) {
            pstmt.setInt(1, Integer.parseInt(id));
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                nameField.setText(rs.getString("FullName"));
                phoneField.setText(rs.getString("PhoneNumber"));
                emailField.setText(rs.getString("Email"));
                model.setRowCount(0);
                model.addRow(new Object[]{
                    rs.getInt("CustomerID"),
                    rs.getString("FullName"),
                    rs.getString("PhoneNumber"),
                    rs.getString("Email")
                });
                countValueLabel.setText(String.valueOf(model.getRowCount()));
            } else {
                JOptionPane pane = new JOptionPane(
                    String.format("No customer found with ID '%s'.", id),
                    JOptionPane.INFORMATION_MESSAGE
                );
                JDialog dialog = pane.createDialog(mainPanel, "Not Found");
                dialog.setModal(false);
                dialog.setVisible(true);
                Timer timer = new Timer(1000, event -> {
                    if (dialog.isVisible()) {
                        dialog.setVisible(false);
                        dialog.dispose();
                    }
                });
                timer.setRepeats(false);
                timer.start();
                nameField.setText("");
                phoneField.setText("");
                emailField.setText("");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(mainPanel, "Error checking customer: " + e.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(mainPanel, "Customer ID must be a number.",
                "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshTable() {
        int confirm = JOptionPane.showConfirmDialog(mainPanel,
            "Are you sure you want to clear all fields and reset the table?",
            "Confirm Refresh",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            loadTableData();
            idField.setText("");
            nameField.setText("");
            phoneField.setText("");
            emailField.setText("");

            JOptionPane pane = new JOptionPane(
                "Table refreshed and fields cleared.",
                JOptionPane.INFORMATION_MESSAGE
            );
            JDialog dialog = pane.createDialog(mainPanel, "Refreshed");
            dialog.setModal(false);
            dialog.setVisible(true);
            Timer timer = new Timer(1500, event -> {
                if (dialog.isVisible()) {
                    dialog.setVisible(false);
                    dialog.dispose();
                }
            });
            timer.setRepeats(false);
            timer.start();
        }
    }

    private void updateCustomer() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(mainPanel, "Customer ID is required for update.",
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (name.isEmpty() && phone.isEmpty() && email.isEmpty()) {
            JOptionPane.showMessageDialog(mainPanel,
                "At least one field (name, phone, or email) must be filled for update.",
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!phone.isEmpty() && phone.length() != 11) {
            JOptionPane.showMessageDialog(mainPanel,
                "Phone number must be exactly 11 digits.",
                "Invalid Phone Number", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!email.isEmpty() && !email.contains("@")) {
            JOptionPane.showMessageDialog(mainPanel,
                "Email must contain an '@' symbol.",
                "Invalid Email", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "UPDATE Tbl_Customers SET FullName = COALESCE(NULLIF(?, ''), FullName), " +
                 "PhoneNumber = COALESCE(NULLIF(?, ''), PhoneNumber), " +
                 "Email = COALESCE(NULLIF(?, ''), Email) WHERE CustomerID = ?")) {
            pstmt.setString(1, name);
            pstmt.setString(2, phone);
            pstmt.setString(3, email);
            pstmt.setInt(4, Integer.parseInt(id));

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                int response = JOptionPane.showConfirmDialog(mainPanel,
                    "Are you sure you want to update customer ID " + id + "?",
                    "Confirm Update", JOptionPane.YES_NO_OPTION);
                if (response == JOptionPane.YES_OPTION) {
                    loadTableData();
                    JOptionPane pane = new JOptionPane(
                        "Customer updated successfully.",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    JDialog dialog = pane.createDialog(mainPanel, "Success");
                    dialog.setModal(false);
                    dialog.setVisible(true);
                    Timer timer = new Timer(1500, event -> {
                        if (dialog.isVisible()) {
                            dialog.setVisible(false);
                            dialog.dispose();
                        }
                    });
                    timer.setRepeats(false);
                    timer.start();
                }
            } else {
                JOptionPane.showMessageDialog(mainPanel,
                    "Customer ID " + id + " not found.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(mainPanel,
                "Error updating customer: " + e.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(mainPanel,
                "Customer ID must be a number.",
                "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteCustomer() {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(mainPanel,
                "Customer ID is required for deletion.",
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Tbl_Customers WHERE CustomerID = ?")) {
            pstmt.setInt(1, Integer.parseInt(id));

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                int response = JOptionPane.showConfirmDialog(mainPanel,
                    "Are you sure you want to delete customer ID " + id + "?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (response == JOptionPane.YES_OPTION) {
                    loadTableData();
                    idField.setText("");
                    nameField.setText("");
                    phoneField.setText("");
                    emailField.setText("");
                    JOptionPane pane = new JOptionPane(
                        "Customer deleted successfully.",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    JDialog dialog = pane.createDialog(mainPanel, "Success");
                    dialog.setModal(false);
                    dialog.setVisible(true);
                    Timer timer = new Timer(1500, event -> {
                        if (dialog.isVisible()) {
                            dialog.setVisible(false);
                            dialog.dispose();
                        }
                    });
                    timer.setRepeats(false);
                    timer.start();
                }
            } else {
                JOptionPane.showMessageDialog(mainPanel,
                    "Customer ID " + id + " not found.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(mainPanel,
                "Error deleting customer: " + e.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(mainPanel,
                "Customer ID must be a number.",
                "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addButtonHoverEffect(JButton button) {
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(Color.decode("#960000"));
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(Color.BLACK);
                button.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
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

    private void customizeTable(JTable table) {
        table.setRowHeight(50);
        table.setFont(new Font("Arial", Font.PLAIN, 15));
        table.setBackground(Color.WHITE);
        table.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

        JTableHeader header = table.getTableHeader();
        header.setBackground(Color.BLACK);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 17));
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 40));

        table.getColumnModel().getColumn(0).setPreferredWidth(60);
        table.getColumnModel().getColumn(1).setPreferredWidth(150);
        table.getColumnModel().getColumn(2).setPreferredWidth(100);
        table.getColumnModel().getColumn(3).setPreferredWidth(200);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        table.setGridColor(Color.BLACK);
        table.setShowGrid(true);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.BLACK));
                return c;
            }
        });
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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new admincustomers());
    }
}