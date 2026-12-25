package project;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.sql.*;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.table.*;
import javax.swing.text.*;

public class repairlogsadmin extends JFrame {
    private Navbar navbar;
    private AdRepairLogs adRepairLogsPanel;

    public repairlogsadmin() {
        setTitle("Repair Logs Admin");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        navbar = new Navbar();
        adRepairLogsPanel = new AdRepairLogs();

        setLayout(new BorderLayout());
        add(navbar.getPanel(), BorderLayout.NORTH);
        add(adRepairLogsPanel.getPanel(), BorderLayout.CENTER);

        adRepairLogsPanel.setTableLineColor(Color.BLACK);
        adRepairLogsPanel.setTableLineWeight(2);
        adRepairLogsPanel.setTableHeaderColor(Color.BLACK);
        adRepairLogsPanel.setTableHeaderTextColor(Color.WHITE);
        adRepairLogsPanel.setButtonColor(Color.BLACK);
        adRepairLogsPanel.setButtonHoverColor(Color.decode("#960000"));
        adRepairLogsPanel.setButtonTextColor(Color.WHITE);

        setVisible(true);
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

            customersButton = new JButton("CUSTOMERS");
            customersButton.setForeground(Color.WHITE);
            customersButton.setFont(navbarFont);
            customersButton.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 40));
            customersButton.setContentAreaFilled(false);
            customersButton.setFocusPainted(false);

            repairRecordButton = new JButton("REPAIR RECORD");
            repairRecordButton.setForeground(Color.WHITE);
            repairRecordButton.setFont(navbarFont);
            repairRecordButton.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 40));
            repairRecordButton.setContentAreaFilled(false);
            repairRecordButton.setFocusPainted(false);

            repairLogsButton = new JButton("REPAIR LOGS");
            repairLogsButton.setForeground(Color.WHITE);
            repairLogsButton.setFont(navbarFont);
            repairLogsButton.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 40));
            repairLogsButton.setContentAreaFilled(false);
            repairLogsButton.setFocusPainted(false);

            inventoryButton = new JButton("INVENTORY");
            inventoryButton.setForeground(Color.WHITE);
            inventoryButton.setFont(navbarFont);
            inventoryButton.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 40));
            inventoryButton.setContentAreaFilled(false);
            inventoryButton.setFocusPainted(false);

            dashboardButton = new JButton("DASHBOARD");
            dashboardButton.setForeground(Color.WHITE);
            dashboardButton.setFont(navbarFont);
            dashboardButton.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 50));
            dashboardButton.setContentAreaFilled(false);
            dashboardButton.setFocusPainted(false);

            customersButton.setAlignmentY(Component.CENTER_ALIGNMENT);
            repairRecordButton.setAlignmentY(Component.CENTER_ALIGNMENT);
            repairLogsButton.setAlignmentY(Component.CENTER_ALIGNMENT);
            inventoryButton.setAlignmentY(Component.CENTER_ALIGNMENT);
            dashboardButton.setAlignmentY(Component.CENTER_ALIGNMENT);

            panel.add(Box.createHorizontalStrut(20));
            panel.add(adminButton);
            panel.add(Box.createHorizontalGlue());
            panel.add(customersButton);
            panel.add(repairRecordButton);
            panel.add(repairLogsButton);
            panel.add(inventoryButton);
            panel.add(dashboardButton);
            panel.add(Box.createHorizontalStrut(20));

            adminButton.addActionListener(e -> handleNavButtonClick("ADMIN"));
            customersButton.addActionListener(e -> handleNavButtonClick("CUSTOMERS"));
            repairRecordButton.addActionListener(e -> handleNavButtonClick("REPAIR RECORD"));
            repairLogsButton.addActionListener(e -> handleNavButtonClick("REPAIR LOGS"));
            inventoryButton.addActionListener(e -> handleNavButtonClick("INVENTORY"));
            dashboardButton.addActionListener(e -> handleNavButtonClick("DASHBOARD"));

            addHoverEffect(adminButton);
            addHoverEffect(customersButton);
            addHoverEffect(repairRecordButton);
            addHoverEffect(repairLogsButton);
            addHoverEffect(inventoryButton);
            addHoverEffect(dashboardButton);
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
                return new Font(adminFont) {
                };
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
                        repairlogsadmin.this.dispose();
                    });
                    break;
                case "CUSTOMERS":
                    SwingUtilities.invokeLater(() -> {
                        new admincustomers();
                        repairlogsadmin.this.dispose();
                    });
                    break;
                case "REPAIR RECORD":
                    SwingUtilities.invokeLater(() -> {
                        new adminrepairrecord();
                        repairlogsadmin.this.dispose();
                    });
                    break;
                case "REPAIR LOGS":
                    SwingUtilities.invokeLater(() -> {
                        new repairlogsadmin();
                        repairlogsadmin.this.dispose();
                    });
                    break;
                case "INVENTORY":
                    SwingUtilities.invokeLater(() -> {
                        new AdminInventory();
                        repairlogsadmin.this.dispose();
                    });
                    break;
            }
        }
    }

    class AdRepairLogs {
        private JPanel panel;
        private JTable table;
        private JLabel titleLabel;
        private Font PanelFont;
        private DefaultTableModel tableModel;

        private Color tableLineColor = Color.BLACK;
        private int tableLineWeight = 2;
        private Color tableHeaderColor = Color.BLACK;
        private Color tableHeaderTextColor = Color.WHITE;
        private Color buttonColor = Color.BLACK;
        private Color buttonHoverColor = Color.decode("#960000");
        private Color buttonTextColor = Color.WHITE;
        private JTextField customerIdFieldLeft;
        private JTextField repairstatusFieldLeft;
        private JTextField customerIdFieldRight;
        private JTextField logIdField;
        private JComboBox<String> changeStatusCombo;
        private JComboBox<String> paymentMethodCombo;
        private JButton checkButton, refreshButton, updateButton, deleteButton;
        private DatabaseConnection dbConnection;

        public AdRepairLogs() {
            dbConnection = new DatabaseConnection();

            PanelFont = loadPanelFont("src/project/Saved by Zero Rg.otf", 55);
            panel = new JPanel(new BorderLayout());
            panel.setBackground(Color.WHITE);

            titleLabel = new JLabel("REPAIR LOGS", SwingConstants.CENTER);
            titleLabel.setFont(PanelFont);
            titleLabel.setForeground(Color.BLACK);
            titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
            panel.add(titleLabel, BorderLayout.NORTH);

            String[] columnNames = {"LOG ID", "CUSTOMER ID", "CUSTOMER NAME", "CAR BRAND", "MODEL", "DATE OF REPAIR", "TIME OF REPAIR", "TOTAL AMOUNT", "PAYMENT METHOD", "REPAIR STATUS"};
            tableModel = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            table = new JTable(tableModel);
            customizeTable();

            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 30));
            scrollPane.setBackground(Color.WHITE);
            scrollPane.getViewport().setBackground(Color.WHITE);
            panel.add(scrollPane, BorderLayout.CENTER);
            panel.add(createInputPanel(160), BorderLayout.SOUTH);

            loadTableData();
        }

        private void loadTableData() {
            tableModel.setRowCount(0);
            String query = "SELECT rl.RepairLogsID, rl.CustomerID, c.FullName, rl.CarBrand, rl.Model, rl.DateOfDiagnosis, rl.TotalAmount, rl.PaymentMethod, rl.Status " +
                           "FROM Tbl_RepairLogs rl JOIN Tbl_Customers c ON rl.CustomerID = c.CustomerID";
            try (Connection conn = dbConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query);
                 ResultSet rs = stmt.executeQuery()) {
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
                DecimalFormat currencyFormat = new DecimalFormat("₱#,##0.00");
                while (rs.next()) {
                    Object[] row = new Object[10];
                    row[0] = rs.getInt("RepairLogsID");
                    row[1] = rs.getInt("CustomerID");
                    row[2] = rs.getString("FullName");
                    row[3] = rs.getString("CarBrand");
                    row[4] = rs.getString("Model");
                    Timestamp timestamp = rs.getTimestamp("DateOfDiagnosis");
                    row[5] = dateFormat.format(timestamp);
                    row[6] = timeFormat.format(timestamp);
                    double totalAmount = rs.getDouble("TotalAmount");
                    row[7] = rs.wasNull() ? "N/A" : currencyFormat.format(totalAmount);
                    row[8] = rs.getString("PaymentMethod");
                    row[9] = rs.getString("Status");
                    tableModel.addRow(row);
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(panel,
                    "Error loading table data: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }

        private JPanel createInputPanel(int columnGap) {
            JPanel inputPanel = new JPanel(new GridBagLayout());
            inputPanel.setBackground(Color.decode("#EBEBEC"));
            inputPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(15, 15, 15, 15);
            gbc.fill = GridBagConstraints.HORIZONTAL;

            Font fieldFont = new Font("Arial", Font.PLAIN, 14);

            JLabel customerIdLabelLeft = new JLabel("Customer ID");
            customerIdFieldLeft = new JTextField(15);
            customerIdFieldLeft.setFont(fieldFont);
            customerIdFieldLeft.setPreferredSize(new Dimension(250, 30));
            customerIdFieldLeft.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
            ((AbstractDocument) customerIdFieldLeft.getDocument()).setDocumentFilter(new DocumentFilter() {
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
            customerIdFieldLeft.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                        checkFields();
                    }
                }
            });

            JLabel repairstatusLabelLeft = new JLabel("Repair Status");
            repairstatusFieldLeft = new JTextField(15);
            repairstatusFieldLeft.setFont(fieldFont);
            repairstatusFieldLeft.setPreferredSize(new Dimension(250, 30));
            repairstatusFieldLeft.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
            repairstatusFieldLeft.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                        checkFields();
                    }
                }
            });

            checkButton = new JButton("CHECK");
            styleButton(checkButton);

            refreshButton = new JButton("REFRESH");
            styleButton(refreshButton);

            JLabel customerIdLabelRight = new JLabel("Customer ID");
            customerIdFieldRight = new JTextField(15);
            customerIdFieldRight.setFont(fieldFont);
            customerIdFieldRight.setPreferredSize(new Dimension(250, 30));
            customerIdFieldRight.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
            ((AbstractDocument) customerIdFieldRight.getDocument()).setDocumentFilter(new DocumentFilter() {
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
            customerIdFieldRight.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                        updateStatus();
                    }
                }
            });

            JLabel logIdLabel = new JLabel("Log ID");
            logIdField = new JTextField(15);
            logIdField.setFont(fieldFont);
            logIdField.setPreferredSize(new Dimension(250, 30));
            logIdField.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
            ((AbstractDocument) logIdField.getDocument()).setDocumentFilter(new DocumentFilter() {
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
            logIdField.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                        updateStatus();
                    }
                }
            });

            JLabel paymentMethodLabel = new JLabel("Payment Method");
            paymentMethodCombo = new JComboBox<>(new String[]{"", "Cash", "GCash"});
            paymentMethodCombo.setFont(fieldFont);
            paymentMethodCombo.setPreferredSize(new Dimension(150, 30));
            paymentMethodCombo.setBackground(Color.WHITE);
            paymentMethodCombo.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
            paymentMethodCombo.setUI(new BasicComboBoxUI() {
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

            JLabel changeStatusLabel = new JLabel("Change Status");
            changeStatusCombo = new JComboBox<>(new String[]{"", "Pending", "Confirmed", "Completed", "Canceled"});
            changeStatusCombo.setFont(fieldFont);
            changeStatusCombo.setPreferredSize(new Dimension(150, 30));
            changeStatusCombo.setBackground(Color.WHITE);
            changeStatusCombo.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
            changeStatusCombo.setUI(new BasicComboBoxUI() {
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

            updateButton = new JButton("UPDATE");
            styleButton(updateButton);

            deleteButton = new JButton("DELETE");
            styleButton(deleteButton);

            gbc.gridx = 0;
            gbc.gridy = 0;
            inputPanel.add(customerIdLabelLeft, gbc);

            gbc.gridx = 1;
            inputPanel.add(repairstatusLabelLeft, gbc);

            gbc.gridx = 0;
            gbc.gridy = 1;
            inputPanel.add(customerIdFieldLeft, gbc);

            gbc.gridx = 1;
            inputPanel.add(repairstatusFieldLeft, gbc);

            gbc.gridx = 0;
            gbc.gridy = 2;
            inputPanel.add(checkButton, gbc);

            gbc.gridx = 1;
            inputPanel.add(refreshButton, gbc);

            gbc.gridx = 2;
            gbc.gridy = 0;
            gbc.gridheight = 3;
            inputPanel.add(Box.createHorizontalStrut(columnGap), gbc);

            gbc.gridheight = 1;
            gbc.gridx = 3;
            gbc.gridy = 0;
            inputPanel.add(customerIdLabelRight, gbc);
            gbc.gridy = 1;
            inputPanel.add(customerIdFieldRight, gbc);

            gbc.gridx = 4;
            gbc.gridy = 0;
            inputPanel.add(logIdLabel, gbc);
            gbc.gridy = 1;
            inputPanel.add(logIdField, gbc);

            gbc.gridx = 5;
            gbc.gridy = 0;
            inputPanel.add(paymentMethodLabel, gbc);
            gbc.gridy = 1;
            inputPanel.add(paymentMethodCombo, gbc);

            gbc.gridx = 3;
            gbc.gridy = 2;
            inputPanel.add(updateButton, gbc);

            gbc.gridx = 4;
            gbc.gridy = 2;
            inputPanel.add(changeStatusCombo, gbc);

            gbc.gridx = 5;
            gbc.gridy = 2;
            inputPanel.add(deleteButton, gbc);

            checkButton.addActionListener(e -> checkFields());
            refreshButton.addActionListener(e -> refreshFields());
            updateButton.addActionListener(e -> updateStatus());
            deleteButton.addActionListener(e -> deleteRecord());

            return inputPanel;
        }

        private void styleButton(JButton button) {
            button.setBackground(buttonColor);
            button.setForeground(buttonTextColor);
            button.setFont(new Font("Arial", Font.BOLD, 15));
            button.setFocusPainted(false);
            button.setContentAreaFilled(false);
            button.setBorder(new RoundedBorder(30, Color.decode("#960000"), 2));
            button.setPreferredSize(new Dimension(105, 50));
            button.setOpaque(false);
            button.setUI(new BasicButtonUI() {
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
            addButtonHoverEffect(button);
        }

        private void addButtonHoverEffect(JButton button) {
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

        private void checkFields() {
            String customerId = customerIdFieldLeft.getText().trim();
            String repairStatus = repairstatusFieldLeft.getText().trim();

            if (customerId.isEmpty() && repairStatus.isEmpty()) {
                JOptionPane.showMessageDialog(panel,
                    "Please enter either a Customer ID or Repair Status to search.",
                    "Missing Input",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            StringBuilder query = new StringBuilder(
                "SELECT rl.RepairLogsID, rl.CustomerID, c.FullName, rl.CarBrand, rl.Model, rl.DateOfDiagnosis, rl.TotalAmount, rl.PaymentMethod, rl.Status " +
                "FROM Tbl_RepairLogs rl JOIN Tbl_Customers c ON rl.CustomerID = c.CustomerID WHERE 1=1"
            );
            if (!customerId.isEmpty()) {
                query.append(" AND rl.CustomerID = ?");
            }
            if (!repairStatus.isEmpty()) {
                query.append(" AND rl.Status LIKE ?");
            }

            tableModel.setRowCount(0);
            boolean found = false;

            try (Connection conn = dbConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query.toString())) {
                int paramIndex = 1;
                if (!customerId.isEmpty()) {
                    stmt.setInt(paramIndex++, Integer.parseInt(customerId));
                }
                if (!repairStatus.isEmpty()) {
                    stmt.setString(paramIndex, "%" + repairStatus + "%");
                }

                ResultSet rs = stmt.executeQuery();
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
                DecimalFormat currencyFormat = new DecimalFormat("₱#,##0.00");

                while (rs.next()) {
                    Object[] row = new Object[10];
                    row[0] = rs.getInt("RepairLogsID");
                    row[1] = rs.getInt("CustomerID");
                    row[2] = rs.getString("FullName");
                    row[3] = rs.getString("CarBrand");
                    row[4] = rs.getString("Model");
                    Timestamp timestamp = rs.getTimestamp("DateOfDiagnosis");
                    row[5] = dateFormat.format(timestamp);
                    row[6] = timeFormat.format(timestamp);
                    double totalAmount = rs.getDouble("TotalAmount");
                    row[7] = rs.wasNull() ? "N/A" : currencyFormat.format(totalAmount);
                    row[8] = rs.getString("PaymentMethod");
                    row[9] = rs.getString("Status");
                    tableModel.addRow(row);
                    found = true;

                    if (tableModel.getRowCount() == 1) {
                        logIdField.setText(row[0].toString());
                        customerIdFieldRight.setText(row[1].toString());
                        paymentMethodCombo.setSelectedItem(row[8].toString());
                        changeStatusCombo.setSelectedItem(row[9].toString());
                        table.setRowSelectionInterval(0, 0);
                    }
                }

                if (!found) {
                    JOptionPane pane = new JOptionPane(
                        "No logs found matching the criteria.",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    JDialog dialog = pane.createDialog(panel, "No Results");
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
                    clearFields();
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(panel,
                    "Error searching logs: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(panel,
                    "Customer ID must be a valid number.",
                    "Invalid Input",
                    JOptionPane.WARNING_MESSAGE);
            }
        }

        private void refreshFields() {
            int confirm = JOptionPane.showConfirmDialog(panel,
                "Are you sure you want to clear all fields and reset the table?",
                "Confirm Refresh",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                clearFields();
                loadTableData();
                table.clearSelection();

                JOptionPane pane = new JOptionPane(
                    "Fields cleared and table reset.",
                    JOptionPane.INFORMATION_MESSAGE
                );
                JDialog dialog = pane.createDialog(panel, "Refreshed");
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

        private void updateStatus() {
            String logId = logIdField.getText().trim();
            String selectedStatus = (String) changeStatusCombo.getSelectedItem();
            String selectedPaymentMethod = (String) paymentMethodCombo.getSelectedItem();

            if (logId.isEmpty()) {
                JOptionPane.showMessageDialog(panel,
                    "Please enter a Log ID.",
                    "Missing Input",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (selectedStatus == null || selectedStatus.isEmpty()) {
                JOptionPane.showMessageDialog(panel,
                    "Please select a status.",
                    "Missing Input",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (selectedPaymentMethod == null || selectedPaymentMethod.isEmpty()) {
                JOptionPane.showMessageDialog(panel,
                    "Please select a payment method.",
                    "Missing Input",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            String query = "UPDATE Tbl_RepairLogs SET Status = ?, PaymentMethod = ? WHERE RepairLogsID = ?";
            try (Connection conn = dbConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setString(1, selectedStatus);
                stmt.setString(2, selectedPaymentMethod);
                stmt.setInt(3, Integer.parseInt(logId));
                int affectedRows = stmt.executeUpdate();

                if (affectedRows > 0) {
                    for (int i = 0; i < tableModel.getRowCount(); i++) {
                        if (tableModel.getValueAt(i, 0).toString().equals(logId)) {
                            tableModel.setValueAt(selectedPaymentMethod, i, 8);
                            tableModel.setValueAt(selectedStatus, i, 9);
                            break;
                        }
                    }

                    if (selectedStatus.equals("Completed")) {
                        String emailQuery = "SELECT c.Email, c.FullName, rl.CustomerID " +
                                           "FROM Tbl_RepairLogs rl " +
                                           "JOIN Tbl_Customers c ON rl.CustomerID = c.CustomerID " +
                                           "WHERE rl.RepairLogsID = ?";
                        try (PreparedStatement emailStmt = conn.prepareStatement(emailQuery)) {
                            emailStmt.setInt(1, Integer.parseInt(logId));
                            ResultSet rs = emailStmt.executeQuery();
                            if (rs.next()) {
                                String email = rs.getString("Email");
                                String fullName = rs.getString("FullName");
                                String customerId = rs.getString("CustomerID");
                                if (email != null && !email.isEmpty()) {
                                    EmailNotif.sendEmail(email, fullName, logId, customerId);
                                    JOptionPane pane = new JOptionPane(
                                        String.format("Status for Log ID %s updated to %s and email sent to %s.", logId, selectedStatus, email),
                                        JOptionPane.INFORMATION_MESSAGE
                                    );
                                    JDialog dialog = pane.createDialog(panel, "Success");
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
                                } else {
                                    JOptionPane.showMessageDialog(panel,
                                        String.format("Status for Log ID %s updated to %s, but no email address found for the customer.", logId, selectedStatus),
                                        "No Email",
                                        JOptionPane.WARNING_MESSAGE);
                                }
                            } else {
                                JOptionPane.showMessageDialog(panel,
                                    String.format("Status for Log ID %s updated to %s, but customer information not found.", logId, selectedStatus),
                                    "Customer Not Found",
                                    JOptionPane.WARNING_MESSAGE);
                            }
                        }
                    } else {
                        JOptionPane pane = new JOptionPane(
                            String.format("Status for Log ID %s updated to %s.", logId, selectedStatus),
                            JOptionPane.INFORMATION_MESSAGE
                        );
                        JDialog dialog = pane.createDialog(panel, "Success");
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

                    clearFields();
                    table.clearSelection();
                } else {
                    JOptionPane.showMessageDialog(panel,
                        String.format("No log found with Log ID '%s'.", logId),
                        "Log Not Found",
                        JOptionPane.WARNING_MESSAGE);
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(panel,
                    "Error updating status: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(panel,
                    "Log ID must be a valid number.",
                    "Invalid Input",
                    JOptionPane.WARNING_MESSAGE);
            }
        }

        private void deleteRecord() {
            String logId = logIdField.getText().trim();

            if (logId.isEmpty()) {
                JOptionPane.showMessageDialog(panel,
                    "Please enter a Log ID to delete.",
                    "Missing Input",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(panel,
                String.format("Are you sure you want to delete Log ID %s? This action cannot be undone.", logId),
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                String query = "DELETE FROM Tbl_RepairLogs WHERE RepairLogsID = ?";
                try (Connection conn = dbConnection.getConnection();
                     PreparedStatement stmt = conn.prepareStatement(query)) {
                    stmt.setInt(1, Integer.parseInt(logId));
                    int affectedRows = stmt.executeUpdate();

                    if (affectedRows > 0) {
                        for (int i = 0; i < tableModel.getRowCount(); i++) {
                            if (tableModel.getValueAt(i, 0).toString().equals(logId)) {
                                tableModel.removeRow(i);
                                break;
                            }
                        }

                        JOptionPane pane = new JOptionPane(
                            String.format("Log ID %s deleted successfully.", logId),
                            JOptionPane.INFORMATION_MESSAGE
                        );
                        JDialog dialog = pane.createDialog(panel, "Success");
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

                        clearFields();
                        table.clearSelection();
                    } else {
                        JOptionPane.showMessageDialog(panel,
                            String.format("No log found with Log ID '%s'.", logId),
                            "Log Not Found",
                            JOptionPane.WARNING_MESSAGE);
                    }
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(panel,
                        "Error deleting log: " + e.getMessage(),
                        "Database Error",
                        JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(panel,
                        "Log ID must be a valid number.",
                        "Invalid Input",
                        JOptionPane.WARNING_MESSAGE);
                }
            }
        }

        private void clearFields() {
            customerIdFieldLeft.setText("");
            repairstatusFieldLeft.setText("");
            customerIdFieldRight.setText("");
            logIdField.setText("");
            changeStatusCombo.setSelectedIndex(0);
            paymentMethodCombo.setSelectedIndex(0);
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

        private void customizeTable() {
            table.setRowHeight(50);
            table.setFont(new Font("Arial", Font.PLAIN, 15));
            table.setBackground(Color.WHITE);
            table.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

            JTableHeader header = table.getTableHeader();
            header.setBackground(tableHeaderColor);
            header.setForeground(tableHeaderTextColor);
            header.setFont(new Font("Arial", Font.BOLD, 17));
            header.setPreferredSize(new Dimension(header.getPreferredSize().width, 40));

            table.getColumnModel().getColumn(0).setPreferredWidth(60);  // Log ID
            table.getColumnModel().getColumn(1).setPreferredWidth(80);  // Customer ID
            table.getColumnModel().getColumn(2).setPreferredWidth(100); // Customer Name
            table.getColumnModel().getColumn(3).setPreferredWidth(80);  // Car Brand
            table.getColumnModel().getColumn(4).setPreferredWidth(80);  // Model
            table.getColumnModel().getColumn(5).setPreferredWidth(150); // Date of Repair
            table.getColumnModel().getColumn(6).setPreferredWidth(100); // Time of Repair
            table.getColumnModel().getColumn(7).setPreferredWidth(100); // Total Amount
            table.getColumnModel().getColumn(8).setPreferredWidth(100); // Payment Method
            table.getColumnModel().getColumn(9).setPreferredWidth(100); // Repair Status

            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
            for (int i = 0; i < table.getColumnCount(); i++) {
                table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
            }

            table.setGridColor(tableLineColor);
            table.setShowGrid(true);

            table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    setBorder(BorderFactory.createMatteBorder(0, 0, tableLineWeight, 0, tableLineColor));
                    return c;
                }
            });
        }

        public void setTableLineColor(Color color) {
            this.tableLineColor = color;
            customizeTable();
        }

        public void setTableLineWeight(int weight) {
            this.tableLineWeight = weight;
            customizeTable();
        }

        public void setTableHeaderColor(Color color) {
            this.tableHeaderColor = color;
            customizeTable();
        }

        public void setTableHeaderTextColor(Color color) {
            this.tableHeaderTextColor = color;
            customizeTable();
        }

        public void setButtonColor(Color color) {
            this.buttonColor = color;
            JButton[] buttons = {checkButton, refreshButton, updateButton, deleteButton};
            for (JButton button : buttons) {
                button.setBackground(color);
            }
        }

        public void setButtonHoverColor(Color color) {
            this.buttonHoverColor = color;
        }

        public void setButtonTextColor(Color color) {
            this.buttonTextColor = color;
            JButton[] buttons = {checkButton, refreshButton, updateButton, deleteButton};
            for (JButton button : buttons) {
                button.setForeground(color);
            }
        }

        public void setColumnGap(int gap) {
            panel.remove(2);
            panel.add(createInputPanel(gap), BorderLayout.SOUTH);
            panel.revalidate();
            panel.repaint();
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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new repairlogsadmin();
        });
    }
}