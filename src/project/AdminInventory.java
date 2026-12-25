package project;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.border.AbstractBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.Rectangle;

class AdminInventory extends JFrame {
    private Navbar navbar;
    private InventoryPanel inventoryPanel;

    public AdminInventory() {
        setTitle("Inventory Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        navbar = new Navbar();
        inventoryPanel = new InventoryPanel();

        setLayout(new BorderLayout());
        add(navbar.getPanel(), BorderLayout.NORTH);
        add(inventoryPanel.getPanel(), BorderLayout.CENTER);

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
            navbarFont = loadNavbarFont(
                "src/project/navbarfont.otf",
                18
            );
            adminFont = loadNavbarFont(
                "src/project/Cocogoose-Pro-Darkmode-Italic-trial.ttf",
                35
            );

            panel = new JPanel();
            panel.setBackground(Color.decode("#16171f"));
            panel.setBounds(0, 0, 0, 100);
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
                        AdminInventory.this.dispose();
                    });
                    break;
                case "CUSTOMERS":
                    SwingUtilities.invokeLater(() -> {
                        new admincustomers();
                        AdminInventory.this.dispose();
                    });
                    break;
                case "REPAIR RECORD":
                    SwingUtilities.invokeLater(() -> {
                        new adminrepairrecord();
                        AdminInventory.this.dispose();
                    });
                    break;
                case "REPAIR LOGS":
                    SwingUtilities.invokeLater(() -> {
                        new repairlogsadmin();
                        AdminInventory.this.dispose();
                    });
                    break;
                case "INVENTORY":
                    SwingUtilities.invokeLater(() -> {
                        new AdminInventory();
                        AdminInventory.this.dispose();
                    });
                    break;
            }
        }
    }

    class InventoryPanel {
        private JPanel panel;
        private JTable table;
        private JButton addButton;
        private JButton updateButton;
        private JButton deleteButton;
        private JButton refreshButton;
        private JLabel titleLabel;
        private Font panelFont;
        private JTextField inventoryIdField;
        private JTextField itemNameField;
        private JTextField stockField;
        private JTextField unitPriceField;
        private DatabaseConnection dbConnection;
        private Timer idSearchTimer; // Timer for inventoryIdField debouncing
        private Timer nameSearchTimer; // Timer for itemNameField debouncing
        private boolean isEnterPressed; // Flag to track Enter key press

        private Color tableLineColor = Color.BLACK;
        private int tableLineWeight = 1;
        private Color tableHeaderColor = Color.BLACK;
        private Color tableHeaderTextColor = Color.WHITE;
        private Color buttonColor = Color.BLACK;
        private Color buttonHoverColor = Color.decode("#960000");
        private Color buttonTextColor = Color.WHITE;

        public InventoryPanel() {
            dbConnection = new DatabaseConnection();

            panelFont = loadPanelFont(
                "src/project/Saved by Zero Rg.otf",
                55
            );

            panel = new JPanel(new BorderLayout());
            panel.setBackground(Color.WHITE);

            titleLabel = new JLabel("INVENTORY", SwingConstants.CENTER);
            titleLabel.setFont(panelFont);
            titleLabel.setForeground(Color.BLACK);
            titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
            panel.add(titleLabel, BorderLayout.NORTH);

            JPanel leftPanel = new JPanel();
            leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
            leftPanel.setBackground(Color.WHITE);
            leftPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 15, 20));
            leftPanel.setPreferredSize(new Dimension(250, 0));

            Font fieldFont = new Font("Arial", Font.PLAIN, 14);

            JLabel inventoryIdLabel = new JLabel("Inventory ID");
            inventoryIdField = new JTextField(15);
            inventoryIdField.setFont(fieldFont);
            inventoryIdField.setPreferredSize(new Dimension(100, 30));
            inventoryIdField.setBorder(new RoundedBorder(10, Color.BLACK, 0.5f));
            JPanel inventoryIdPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
            inventoryIdPanel.setBackground(Color.WHITE);
            inventoryIdPanel.add(inventoryIdLabel);
            inventoryIdPanel.add(inventoryIdField);

            JLabel itemNameLabel = new JLabel("Item Name");
            itemNameField = new JTextField(15);
            itemNameField.setFont(fieldFont);
            itemNameField.setPreferredSize(new Dimension(100, 30));
            itemNameField.setBorder(new RoundedBorder(10, Color.BLACK, 0.5f));
            JPanel itemNamePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
            itemNamePanel.setBackground(Color.WHITE);
            itemNamePanel.add(itemNameLabel);
            itemNamePanel.add(itemNameField);

            JLabel stockLabel = new JLabel("Stocks");
            stockField = new JTextField(15);
            stockField.setFont(fieldFont);
            stockField.setPreferredSize(new Dimension(100, 30));
            stockField.setBorder(new RoundedBorder(10, Color.BLACK, 0.5f));
            JPanel stockPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
            stockPanel.setBackground(Color.WHITE);
            stockPanel.add(stockLabel);
            stockPanel.add(stockField);

            JLabel unitPriceLabel = new JLabel("Unit Price");
            unitPriceField = new JTextField(15);
            unitPriceField.setFont(fieldFont);
            unitPriceField.setPreferredSize(new Dimension(100, 30));
            unitPriceField.setBorder(new RoundedBorder(10, Color.BLACK, 0.5f));
            JPanel unitPricePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
            unitPricePanel.setBackground(Color.WHITE);
            unitPricePanel.add(unitPriceLabel);
            unitPricePanel.add(unitPriceField);

            leftPanel.add(Box.createVerticalGlue());
            leftPanel.add(inventoryIdPanel);
            leftPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            leftPanel.add(itemNamePanel);
            leftPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            leftPanel.add(stockPanel);
            leftPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            leftPanel.add(unitPricePanel);
            leftPanel.add(Box.createVerticalGlue());

            JPanel buttonPanel = new JPanel();
            buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
            buttonPanel.setBackground(Color.WHITE);
            buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 10));
            buttonPanel.setPreferredSize(new Dimension(115, 0));

            addButton = new JButton("ADD");
            updateButton = new JButton("UPDATE");
            deleteButton = new JButton("DELETE");
            refreshButton = new JButton("REFRESH");

            JButton[] buttons = {addButton, updateButton, deleteButton, refreshButton};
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
            buttonPanel.add(addButton);
            buttonPanel.add(Box.createRigidArea(new Dimension(0, 20)));
            buttonPanel.add(updateButton);
            buttonPanel.add(Box.createRigidArea(new Dimension(0, 20)));
            buttonPanel.add(deleteButton);
            buttonPanel.add(Box.createRigidArea(new Dimension(0, 20)));
            buttonPanel.add(refreshButton);
            buttonPanel.add(Box.createVerticalGlue());

            String[] columnNames = {
                "INVENTORY ID",
                "AUTOMOTIVE ITEM NAME",
                "UNIT PRICE",
                "STOCK LEFT",
                "AVAILABILITY STATUS"
            };
            DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            table = new JTable(model);
            customizeTable();

            loadTableData();

            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 30));
            scrollPane.setBackground(Color.WHITE);
            scrollPane.getViewport().setBackground(Color.WHITE);
            scrollPane.setPreferredSize(new Dimension(800, 600));

            JPanel tablePanel = new JPanel(new BorderLayout());
            tablePanel.setBackground(Color.WHITE);
            tablePanel.add(scrollPane, BorderLayout.CENTER);

            JPanel contentPanel = new JPanel();
            contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.X_AXIS));
            contentPanel.setBackground(Color.WHITE);
            contentPanel.add(leftPanel);
            contentPanel.add(Box.createRigidArea(new Dimension(10, 0)));
            contentPanel.add(buttonPanel);
            contentPanel.add(Box.createRigidArea(new Dimension(10, 0)));
            contentPanel.add(tablePanel);

            panel.add(contentPanel, BorderLayout.CENTER);

            addButton.addActionListener(e -> addItem());
            updateButton.addActionListener(e -> updateItem());
            deleteButton.addActionListener(e -> deleteItem());
            refreshButton.addActionListener(e -> refreshTable());

            // Initialize separate timers for debouncing (300ms delay for smoother feel)
            idSearchTimer = new Timer(300, e -> searchItem());
            idSearchTimer.setRepeats(false);
            nameSearchTimer = new Timer(300, e -> searchItem());
            nameSearchTimer.setRepeats(false);

            // Initialize Enter key flag
            isEnterPressed = false;

            // KeyListener for all input fields to handle Enter key for ADD button
            KeyAdapter addItemKeyListener = new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent evt) {
                    if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
                        addItem();
                    }
                }
            };

            // Add KeyListener to itemNameField for debounced search and Enter key
            itemNameField.addKeyListener(new KeyAdapter() {
                @Override
                public void keyReleased(KeyEvent evt) {
                    if (evt.getKeyCode() != KeyEvent.VK_ENTER) {
                        // Restart the timer on each keystroke, except for Enter
                        if (nameSearchTimer.isRunning()) {
                            nameSearchTimer.restart();
                        } else {
                            nameSearchTimer.start();
                        }
                    }
                }

                @Override
                public void keyPressed(KeyEvent evt) {
                    if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
                        nameSearchTimer.stop(); // Stop the debounce timer
                        isEnterPressed = true;
                        searchItem(); // Trigger search immediately
                        isEnterPressed = false;
                    }
                }
            });
            itemNameField.addKeyListener(addItemKeyListener);

            // Add KeyListener to inventoryIdField for debounced search and Enter key with numeric validation
            inventoryIdField.addKeyListener(new KeyAdapter() {
                @Override
                public void keyReleased(KeyEvent evt) {
                    if (evt.getKeyCode() != KeyEvent.VK_ENTER) {
                        String input = inventoryIdField.getText().trim();
                        // Only trigger search for numeric input or empty string
                        if (input.isEmpty() || input.matches("\\d+")) {
                            if (idSearchTimer.isRunning()) {
                                idSearchTimer.restart();
                            } else {
                                idSearchTimer.start();
                            }
                        }
                    }
                }

                @Override
                public void keyPressed(KeyEvent evt) {
                    if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
                        String input = inventoryIdField.getText().trim();
                        // Only trigger search for numeric input or empty string
                        if (input.isEmpty() || input.matches("\\d+")) {
                            idSearchTimer.stop(); // Stop the debounce timer
                            isEnterPressed = true;
                            searchItem(); // Trigger search immediately
                            isEnterPressed = false;
                        }
                    }
                }
            });
            inventoryIdField.addKeyListener(addItemKeyListener);

            // Add KeyListener to stockField and unitPriceField for Enter key to trigger ADD
            stockField.addKeyListener(addItemKeyListener);
            unitPriceField.addKeyListener(addItemKeyListener);

            table.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (e.getClickCount() == 2 && !e.isConsumed()) {
                        e.consume();
                        int row = table.getSelectedRow();
                        if (row != -1) {
                            populateFieldsFromRow(row);
                        }
                    }
                }
            });
        }

        private void populateFieldsFromRow(int row) {
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            String inventoryId = model.getValueAt(row, 0).toString();
            String itemName = model.getValueAt(row, 1).toString();
            String unitPrice = model.getValueAt(row, 2).toString().replace("₱", "").replace(",", "");
            String stock = model.getValueAt(row, 3).toString();

            inventoryIdField.setText(inventoryId);
            itemNameField.setText(itemName);
            unitPriceField.setText(unitPrice);
            stockField.setText(stock);
        }

        private void loadTableData() {
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0);

            String query = "SELECT InventoryID, ItemName, UnitPrice, StockLeft, AvailabilityStatus FROM Tbl_Inventory";
            try (Connection conn = dbConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query);
                 ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String formattedPrice = String.format("₱%,.2f", rs.getDouble("UnitPrice"));
                    model.addRow(new Object[]{
                        rs.getInt("InventoryID"),
                        rs.getString("ItemName"),
                        formattedPrice,
                        rs.getInt("StockLeft"),
                        rs.getString("AvailabilityStatus")
                    });
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(
                    panel,
                    "Error loading data: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }

        private void searchItem() {
            String inventoryId = inventoryIdField.getText().trim();
            String itemName = itemNameField.getText().trim();
            DefaultTableModel model = (DefaultTableModel) table.getModel();

            // Only clear non-search fields if a new search is initiated
            if (!inventoryId.isEmpty() || !itemName.isEmpty()) {
                unitPriceField.setText("");
                stockField.setText("");
            }

            // Clear the table
            model.setRowCount(0);

            // Prepare the SQL query
            String query = "SELECT InventoryID, ItemName, UnitPrice, StockLeft, AvailabilityStatus FROM Tbl_Inventory";
            StringBuilder whereClause = new StringBuilder();
            int paramIndex = 1;

            if (isEnterPressed && !inventoryId.isEmpty()) {
                // Exact match for Inventory ID when Enter is pressed
                whereClause.append(" WHERE InventoryID = ?");
            } else if (!inventoryId.isEmpty() || !itemName.isEmpty()) {
                whereClause.append(" WHERE ");
                if (!inventoryId.isEmpty()) {
                    whereClause.append("CAST(InventoryID AS VARCHAR) LIKE ?");
                    if (!itemName.isEmpty()) {
                        whereClause.append(" AND ");
                    }
                }
                if (!itemName.isEmpty()) {
                    whereClause.append("UPPER(ItemName) LIKE UPPER(?)");
                }
            }

            query += whereClause.toString();

            try (Connection conn = dbConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {
                if (isEnterPressed && !inventoryId.isEmpty()) {
                    // Exact match for Inventory ID
                    stmt.setInt(paramIndex++, Integer.parseInt(inventoryId));
                } else {
                    if (!inventoryId.isEmpty()) {
                        stmt.setString(paramIndex++, "%" + inventoryId + "%");
                    }
                    if (!itemName.isEmpty()) {
                        stmt.setString(paramIndex, "%" + itemName + "%");
                    }
                }

                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    String formattedPrice = String.format("₱%,.2f", rs.getDouble("UnitPrice"));
                    model.addRow(new Object[]{
                        rs.getInt("InventoryID"),
                        rs.getString("ItemName"),
                        formattedPrice,
                        rs.getInt("StockLeft"),
                        rs.getString("AvailabilityStatus")
                    });
                }

                // If a single item is found or Enter was pressed, populate fields and highlight row
                if (model.getRowCount() == 1 || (isEnterPressed && !inventoryId.isEmpty())) {
                    if (model.getRowCount() > 0) {
                        inventoryIdField.setText(model.getValueAt(0, 0).toString());
                        itemNameField.setText(model.getValueAt(0, 1).toString());
                        unitPriceField.setText(model.getValueAt(0, 2).toString().replace("₱", "").replace(",", ""));
                        stockField.setText(model.getValueAt(0, 3).toString());
                        table.setRowSelectionInterval(0, 0);
                        // Scroll to the selected row
                        Rectangle rect = table.getCellRect(0, 0, true);
                        table.scrollRectToVisible(rect);
                    } else if (isEnterPressed) {
                        JOptionPane.showMessageDialog(
                            panel,
                            "No item found with Inventory ID '" + inventoryId + "'.",
                            "Item Not Found",
                            JOptionPane.WARNING_MESSAGE
                        );
                    }
                } else {
                    // Clear selection if multiple results or no search criteria
                    table.clearSelection();
                }

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(
                    panel,
                    "Error searching item: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
                );
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    panel,
                    "Please enter a valid numeric Inventory ID.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }

        private void addItem() {
            String name = itemNameField.getText().trim();
            String price = unitPriceField.getText().trim();
            String stock = stockField.getText().trim();

            if (name.isEmpty() || price.isEmpty() || stock.isEmpty()) {
                JOptionPane.showMessageDialog(
                    panel,
                    "Please fill in all fields (Item Name, Stocks, Unit Price).",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            double priceValue;
            int stockValue;
            try {
                priceValue = Double.parseDouble(price);
                if (priceValue < 0) {
                    JOptionPane.showMessageDialog(
                        panel,
                        "Unit Price cannot be negative.",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                stockValue = Integer.parseInt(stock);
                if (stockValue < 0) {
                    JOptionPane.showMessageDialog(
                        panel,
                        "Stocks cannot be negative.",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    panel,
                    "Please enter valid numbers for Stocks and Unit Price.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            String availability = stockValue > 0 ? "Available" : "Out of Stock";
            String query = "INSERT INTO Tbl_Inventory (ItemName, UnitPrice, StockLeft, AvailabilityStatus) VALUES (?, ?, ?, ?)";
            try (Connection conn = dbConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {
                stmt.setString(1, name);
                stmt.setDouble(2, priceValue);
                stmt.setInt(3, stockValue);
                stmt.setString(4, availability);
                int affectedRows = stmt.executeUpdate();

                if (affectedRows > 0) {
                    ResultSet rs = stmt.getGeneratedKeys();
                    int newId = rs.next() ? rs.getInt(1) : -1;

                    loadTableData();

                    JOptionPane pane = new JOptionPane(
                        String.format("Item '%s' with ID '%d' has been successfully added to the inventory.", name, newId),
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
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(
                    panel,
                    "Error adding item: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }

        private void updateItem() {
            String id = inventoryIdField.getText().trim();
            String name = itemNameField.getText().trim();
            String price = unitPriceField.getText().trim();
            String stock = stockField.getText().trim();

            if (id.isEmpty() || name.isEmpty() || price.isEmpty() || stock.isEmpty()) {
                JOptionPane.showMessageDialog(
                    panel,
                    "Please fill in all fields (Inventory ID, Item Name, Stocks, Unit Price).",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            int idValue;
            double priceValue;
            int stockValue;
            try {
                idValue = Integer.parseInt(id);
                priceValue = Double.parseDouble(price);
                if (priceValue < 0) {
                    JOptionPane.showMessageDialog(
                        panel,
                        "Unit Price cannot be negative.",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                stockValue = Integer.parseInt(stock);
                if (stockValue < 0) {
                    JOptionPane.showMessageDialog(
                        panel,
                        "Stocks cannot be negative.",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    panel,
                    "Please enter valid numbers for Inventory ID, Stocks, and Unit Price.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            String availability = stockValue > 0 ? "Available" : "Out of Stock";
            String query = "UPDATE Tbl_Inventory SET ItemName = ?, UnitPrice = ?, StockLeft = ?, AvailabilityStatus = ? WHERE InventoryID = ?";
            try (Connection conn = dbConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setString(1, name);
                stmt.setDouble(2, priceValue);
                stmt.setInt(3, stockValue);
                stmt.setString(4, availability);
                stmt.setInt(5, idValue);
                int affectedRows = stmt.executeUpdate();

                if (affectedRows > 0) {
                    loadTableData();

                    JOptionPane pane = new JOptionPane(
                        String.format("Item '%s' (ID: %s) has been successfully updated.", name, id),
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
                    JOptionPane.showMessageDialog(
                        panel,
                        String.format("No item found with Inventory ID '%s'.", id),
                        "Item Not Found",
                        JOptionPane.WARNING_MESSAGE
                    );
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(
                    panel,
                    "Error updating item: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }

        private void deleteItem() {
            String id = inventoryIdField.getText().trim();

            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(
                    panel,
                    "Please enter an Inventory ID to delete.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            int idValue;
            try {
                idValue = Integer.parseInt(id);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    panel,
                    "Please enter a valid Inventory ID.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            String itemName = "";
            try (Connection conn = dbConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement("SELECT ItemName FROM Tbl_Inventory WHERE InventoryID = ?")) {
                stmt.setInt(1, idValue);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    itemName = rs.getString("ItemName");
                } else {
                    JOptionPane.showMessageDialog(
                        panel,
                        String.format("No item found with Inventory ID '%s'.", id),
                        "Item Not Found",
                        JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(
                    panel,
                    "Error checking item: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                panel,
                String.format("Are you sure you want to delete '%s' (ID: %s)? This action cannot be undone.", itemName, id),
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {
                String query = "DELETE FROM Tbl_Inventory WHERE InventoryID = ?";
                try (Connection conn = dbConnection.getConnection();
                     PreparedStatement stmt = conn.prepareStatement(query)) {
                    stmt.setInt(1, idValue);
                    int affectedRows = stmt.executeUpdate();

                    if (affectedRows > 0) {
                        loadTableData();

                        JOptionPane pane = new JOptionPane(
                            String.format("Item '%s' (ID: %s) has been successfully deleted.", itemName, id),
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
                    }
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(
                        panel,
                        "Error deleting item: " + e.getMessage(),
                        "Database Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        }

        private void refreshTable() {
            int confirm = JOptionPane.showConfirmDialog(
                panel,
                "Are you sure you want to clear all fields and reset the selection?",
                "Confirm Refresh",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {
                clearFields();
                table.clearSelection();
                loadTableData();

                JOptionPane pane = new JOptionPane(
                    "Fields cleared and table refreshed.",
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

        private
        void clearFields() {
            inventoryIdField.setText("");
            itemNameField.setText("");
            unitPriceField.setText("");
            stockField.setText("");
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
            header.setFont(new Font("Arial", Font.BOLD, 20));
            header.setPreferredSize(new Dimension(header.getPreferredSize().width, 40));

            table.getColumnModel().getColumn(0).setPreferredWidth(60);
            table.getColumnModel().getColumn(1).setPreferredWidth(150);
            table.getColumnModel().getColumn(2).setPreferredWidth(100);
            table.getColumnModel().getColumn(3).setPreferredWidth(60);
            table.getColumnModel().getColumn(4).setPreferredWidth(100);

            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
            for (int i = 0; i < table.getColumnCount(); i++) {
                table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
            }

            table.setGridColor(tableLineColor);
            table.setShowGrid(true);

            table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column
                ) {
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
            JButton[] buttons = {addButton, updateButton, deleteButton, refreshButton};
            for (JButton button : buttons) {
                button.setBackground(color);
            }
        }

        public void setButtonHoverColor(Color color) {
            this.buttonHoverColor = color;
        }

        public void setButtonTextColor(Color color) {
            this.buttonTextColor = color;
            JButton[] buttons = {addButton, updateButton, deleteButton, refreshButton};
            for (JButton button : buttons) {
                button.setForeground(color);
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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AdminInventory adminInventory = new AdminInventory();
            adminInventory.inventoryPanel.setTableLineColor(Color.BLACK);
            adminInventory.inventoryPanel.setTableLineWeight(2);
            adminInventory.inventoryPanel.setTableHeaderColor(Color.BLACK);
        });
    }
}