package project;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.table.*;
import javax.swing.text.*;

public class adminrepairdetails extends JFrame {
    private Navbar navbar;
    private JTextField logIdField, quantityField, bottomLogIdField;
    private JComboBox<String> serviceComboBox, itemComboBox;
    private DefaultTableModel tableModel;
    private JTable table;
    private Font panelFont;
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
                        adminrepairdetails.this.dispose();
                    });
                    break;
                case "CUSTOMERS":
                    SwingUtilities.invokeLater(() -> {
                        new admincustomers();
                        adminrepairdetails.this.dispose();
                    });
                    break;
                case "REPAIR RECORD":
                    SwingUtilities.invokeLater(() -> {
                        new adminrepairrecord();
                        adminrepairdetails.this.dispose();
                    });
                    break;
                case "REPAIR LOGS":
                    SwingUtilities.invokeLater(() -> {
                        new repairlogsadmin();
                        adminrepairdetails.this.dispose();
                    });
                    break;
                case "INVENTORY":
                    SwingUtilities.invokeLater(() -> {
                        new AdminInventory();
                        adminrepairdetails.this.dispose();
                    });
                    break;
            }
        }

        public JPanel getPanel() {
            return panel;
        }
    }

    public adminrepairdetails() {
        setTitle("Repair Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        dbConnection = new DatabaseConnection();

        navbar = new Navbar();
        add(navbar.getPanel(), BorderLayout.NORTH);

        JPanel mainPanel = createMainPanel();
        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    private JPanel createMainPanel() {
        panelFont = loadPanelFont("src/project/Saved by Zero Rg.otf", 55);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        titlePanel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel("REPAIR DETAILS");
        titleLabel.setFont(panelFont);
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        titlePanel.add(titleLabel);

        JPanel formPanel = new JPanel(null);
        formPanel.setBackground(Color.WHITE);
        formPanel.setPreferredSize(new Dimension(375, 500));

        Font fieldFont = new Font("Arial", Font.PLAIN, 14);
        Color buttonColor = Color.BLACK;
        Color buttonHoverColor = Color.decode("#960000");
        Color buttonTextColor = Color.WHITE;

        JLabel logIdLabel = new JLabel("LOG ID");
        logIdLabel.setBounds(80, 20, 150, 25);
        logIdLabel.setFont(fieldFont);

        logIdField = new JTextField(10);
        logIdField.setBounds(80, 50, 250, 30);
        logIdField.setFont(fieldFont);
        logIdField.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
        ((AbstractDocument) logIdField.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                if (string == null) return;
                if (string.matches("\\d*")) {
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                if (text == null) return;
                if (text.matches("\\d*")) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }
        });

        JLabel serviceTypeLabel = new JLabel("SERVICE TYPE");
        serviceTypeLabel.setBounds(80, 110, 150, 25);
        serviceTypeLabel.setFont(fieldFont);

        String[] serviceTypes = {"", "Brake Fluid Change", "Brake Cleaning", "Brake Inspection", "Brake Pads Replacement", "Shock Absorber Restoration",
                "Clutch Adjustment", "Brake Rotor Replacement", "Camber Adjustment", "Strut Bar Installation", "Lowering Suspension Installation", "Chassis Stiffening", "Polyurethane Bushings Fabrication",
                "Brake Adjustment", "Brake Bleeding", "Tire Replacement"};
        serviceComboBox = new JComboBox<>(serviceTypes);
        serviceComboBox.setBounds(80, 140, 250, 30);
        serviceComboBox.setFont(fieldFont);
        serviceComboBox.setBackground(Color.WHITE);
        serviceComboBox.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
        serviceComboBox.setUI(new BasicComboBoxUI() {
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

        JLabel itemLabel = new JLabel("AUTOMOTIVE ITEM");
        itemLabel.setBounds(80, 200, 150, 25);
        itemLabel.setFont(fieldFont);

        String[] items = {"", "Brake Fluid (1L)", "Brake Cleaner Spray (500mL)", "Inspection Tools", "Oil Filter", "Air Filter",
                "Brake Pads (Set)", "Shock Absorber (Each)", "Clutch Fluid (1L)", "Brake Rotor (Each)", "Tires (Each)",
                "Camber Adjustment Kit", "Strut Bar", "Lowering Springs (Set)", "Chassis Reinforcement Kit", "Polyurethane Bushings (Set)"};
        itemComboBox = new JComboBox<>(items);
        itemComboBox.setBounds(80, 230, 250, 30);
        itemComboBox.setFont(fieldFont);
        itemComboBox.setBackground(Color.WHITE);
        itemComboBox.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
        itemComboBox.setUI(new BasicComboBoxUI() {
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

        JLabel quantityLabel = new JLabel("QUANTITY");
        quantityLabel.setBounds(80, 290, 150, 25);
        quantityLabel.setFont(fieldFont);

        quantityField = new JTextField(10);
        quantityField.setBounds(80, 320, 250, 30);
        quantityField.setFont(fieldFont);
        quantityField.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
        ((AbstractDocument) quantityField.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                if (string == null) return;
                if (string.matches("\\d*")) {
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                if (text == null) return;
                if (text.matches("\\d*")) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }
        });

        JButton addButton = new JButton("ADD");
        addButton.setBounds(90, 380, 105, 50);
        addButton.setBackground(buttonColor);
        addButton.setForeground(buttonTextColor);
        addButton.setFont(new Font("Arial", Font.BOLD, 15));
        addButton.setFocusPainted(false);
        addButton.setContentAreaFilled(false);
        addButton.setBorder(new RoundedBorder(30, Color.decode("#960000"), 2));
        addButton.setOpaque(false);
        addButton.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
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
        addButtonHoverEffect(addButton);

        JButton deleteButton = new JButton("DELETE");
        deleteButton.setBounds(220, 380, 105, 50);
        deleteButton.setBackground(buttonColor);
        deleteButton.setForeground(buttonTextColor);
        deleteButton.setFont(new Font("Arial", Font.BOLD, 15));
        deleteButton.setFocusPainted(false);
        deleteButton.setContentAreaFilled(false);
        deleteButton.setBorder(new RoundedBorder(30, Color.decode("#960000"), 2));
        deleteButton.setOpaque(false);
        deleteButton.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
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
        addButtonHoverEffect(deleteButton);

        JButton updateButton = new JButton("UPDATE");
        updateButton.setBounds(155, 440, 105, 50);
        updateButton.setBackground(buttonColor);
        updateButton.setForeground(buttonTextColor);
        updateButton.setFont(new Font("Arial", Font.BOLD, 15));
        updateButton.setFocusPainted(false);
        updateButton.setContentAreaFilled(false);
        updateButton.setBorder(new RoundedBorder(30, Color.decode("#960000"), 2));
        updateButton.setOpaque(false);
        updateButton.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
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
        addButtonHoverEffect(updateButton);

        formPanel.add(logIdLabel);
        formPanel.add(logIdField);
        formPanel.add(serviceTypeLabel);
        formPanel.add(serviceComboBox);
        formPanel.add(itemLabel);
        formPanel.add(itemComboBox);
        formPanel.add(quantityLabel);
        formPanel.add(quantityField);
        formPanel.add(addButton);
        formPanel.add(deleteButton);
        formPanel.add(updateButton);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);

        String[] columnNames = {"DETAILS ID", "LOG ID", "CUSTOMER NAME", "QUANTITY", "SERVICE TYPE", "ITEM", "SUB AMOUNT"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        customizeTable(table);

        JScrollPane tableScrollPane = new JScrollPane(table);
        tableScrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 30));
        tableScrollPane.setBackground(Color.WHITE);
        tableScrollPane.getViewport().setBackground(Color.WHITE);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        bottomPanel.setBackground(Color.WHITE);

        JLabel bottomLogIdLabel = new JLabel("LOG ID");
        bottomLogIdLabel.setFont(fieldFont);
        bottomPanel.add(bottomLogIdLabel);

        bottomLogIdField = new JTextField(10);
        bottomLogIdField.setPreferredSize(new Dimension(250, 30));
        bottomLogIdField.setFont(fieldFont);
        bottomLogIdField.setBorder(new RoundedBorder(10, Color.BLACK, 1f));
        ((AbstractDocument) bottomLogIdField.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                if (string == null) return;
                if (string.matches("\\d*")) {
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                if (text == null) return;
                if (text.matches("\\d*")) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }
        });
        bottomPanel.add(bottomLogIdField);

        JButton checkButton = new JButton("CHECK");
        checkButton.setPreferredSize(new Dimension(105, 50));
        checkButton.setBackground(buttonColor);
        checkButton.setForeground(buttonTextColor);
        checkButton.setFont(new Font("Arial", Font.BOLD, 15));
        checkButton.setFocusPainted(false);
        checkButton.setContentAreaFilled(false);
        checkButton.setBorder(new RoundedBorder(30, Color.decode("#960000"), 2));
        checkButton.setOpaque(false);
        checkButton.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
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
        addButtonHoverEffect(checkButton);
        bottomPanel.add(checkButton);

        JButton refreshButton = new JButton("REFRESH");
        refreshButton.setPreferredSize(new Dimension(105, 50));
        refreshButton.setBackground(buttonColor);
        refreshButton.setForeground(buttonTextColor);
        refreshButton.setFont(new Font("Arial", Font.BOLD, 15));
        refreshButton.setFocusPainted(false);
        refreshButton.setContentAreaFilled(false);
        refreshButton.setBorder(new RoundedBorder(30, Color.decode("#960000"), 2));
        refreshButton.setOpaque(false);
        refreshButton.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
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
        addButtonHoverEffect(refreshButton);
        bottomPanel.add(refreshButton);

        // Bind Enter key to addButton (at the root pane level)
        InputMap inputMap = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getRootPane().getActionMap();
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "addRecordAction");
        actionMap.put("addRecordAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addButton.doClick(); // Simulate button click when Enter is pressed
            }
        });

        // Bind Enter key to checkButton when bottomLogIdField is focused
        InputMap bottomLogIdInputMap = bottomLogIdField.getInputMap(JComponent.WHEN_FOCUSED);
        ActionMap bottomLogIdActionMap = bottomLogIdField.getActionMap();
        bottomLogIdInputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "checkRecordAction");
        bottomLogIdActionMap.put("checkRecordAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                checkButton.doClick(); // Simulate button click when Enter is pressed in bottomLogIdField
            }
        });

        tablePanel.add(tableScrollPane, BorderLayout.CENTER);
        tablePanel.add(bottomPanel, BorderLayout.SOUTH);

        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        contentPanel.add(formPanel, BorderLayout.WEST);
        contentPanel.add(tablePanel, BorderLayout.CENTER);

        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        addButton.addActionListener(e -> addRecordToTable());
        updateButton.addActionListener(e -> updateRecordInTable());
        deleteButton.addActionListener(e -> deleteRecordFromTable());
        checkButton.addActionListener(e -> checkRecords());
        refreshButton.addActionListener(e -> refreshTable());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                logIdField.setText(getTableValue(row, 1));
                quantityField.setText(getTableValue(row, 3));
                serviceComboBox.setSelectedItem(getTableValue(row, 4));
                itemComboBox.setSelectedItem(getTableValue(row, 5));
            }
        });

        loadTableData();

        return mainPanel;
    }

    private void loadTableData() {
        tableModel.setRowCount(0);
        String query = "SELECT rd.RepairDetailsID, rd.RepairLogsID, c.FullName, rd.Quantity, st.ServiceName, i.ItemName, rd.TotalAmount " +
                       "FROM Tbl_RepairDetails rd " +
                       "INNER JOIN Tbl_Inventory i ON rd.InventoryID = i.InventoryID " +
                       "INNER JOIN Tbl_ServiceType st ON rd.ServiceTypeID = st.ServiceTypeID " +
                       "INNER JOIN Tbl_RepairLogs rl ON rd.RepairLogsID = rl.RepairLogsID " +
                       "INNER JOIN Tbl_Customers c ON rl.CustomerID = c.CustomerID";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                tableModel.addRow(new Object[]{
                    rs.getInt("RepairDetailsID"),
                    rs.getInt("RepairLogsID"),
                    rs.getString("FullName"),
                    rs.getInt("Quantity"),
                    rs.getString("ServiceName"),
                    rs.getString("ItemName"),
                    rs.getDouble("TotalAmount")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String getTableValue(int row, int column) {
        Object value = tableModel.getValueAt(row, column);
        return value != null ? value.toString() : "";
    }

    private int getDefaultPaymentMethodID() throws SQLException {
        String query = "SELECT TOP 1 PaymentMethodID FROM Tbl_PaymentMethod ORDER BY PaymentMethodID";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("PaymentMethodID");
            } else {
                throw new SQLException("No payment methods found in Tbl_PaymentMethod. Please add at least one payment method.");
            }
        }
    }

    private void updateInventoryStock(int inventoryID, int quantityChange) throws SQLException {
        if (inventoryID == 0) return;

        String selectQuery = "SELECT StockLeft FROM Tbl_Inventory WHERE InventoryID = ?";
        int currentStock = 0;
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement selectStmt = conn.prepareStatement(selectQuery)) {
            selectStmt.setInt(1, inventoryID);
            ResultSet rs = selectStmt.executeQuery();
            if (rs.next()) {
                currentStock = rs.getInt("StockLeft");
            } else {
                throw new SQLException("Inventory item not found: ID " + inventoryID);
            }
        }

        int newStock = currentStock - quantityChange;
        if (newStock < 0) {
            throw new SQLException("Insufficient stock for item ID " + inventoryID + ". Current stock: " + currentStock);
        }

        String updateQuery = "UPDATE Tbl_Inventory SET StockLeft = ?, AvailabilityStatus = ? WHERE InventoryID = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement updateStmt = conn.prepareStatement(updateQuery)) {
            updateStmt.setInt(1, newStock);
            updateStmt.setString(2, newStock > 0 ? "Available" : "Out of Stock");
            updateStmt.setInt(3, inventoryID);
            updateStmt.executeUpdate();
        }
    }

    private void addRecordToTable() {
        String logId = logIdField.getText().trim();
        String quantity = quantityField.getText().trim();
        String serviceType = (String) serviceComboBox.getSelectedItem();
        String item = (String) itemComboBox.getSelectedItem();

        if (logId.isEmpty() || quantity.isEmpty() || (serviceType.isEmpty() && item.isEmpty())) {
            JOptionPane.showMessageDialog(this, "Please fill in LOG ID, QUANTITY, and at least one of SERVICE TYPE or AUTOMOTIVE ITEM.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int repairLogsID = Integer.parseInt(logId);
            int serviceTypeID = getServiceTypeID(serviceType);
            int inventoryID = getInventoryID(item);
            int quantityValue = Integer.parseInt(quantity);
            int paymentMethodID = getDefaultPaymentMethodID();
            double totalAmount = calculateTotalAmount(quantity, serviceType, item);
            String paymentStatus = "Pending";

            String customerName = "";
            String customerQuery = "SELECT c.FullName FROM Tbl_Customers c " +
                                  "INNER JOIN Tbl_RepairLogs rl ON c.CustomerID = rl.CustomerID " +
                                  "WHERE rl.RepairLogsID = ?";
            try (Connection conn = dbConnection.getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(customerQuery)) {
                pstmt.setInt(1, repairLogsID);
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    customerName = rs.getString("FullName");
                } else {
                    JOptionPane.showMessageDialog(this, "Repair Log ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            if (inventoryID != 0) {
                String checkStockQuery = "SELECT StockLeft FROM Tbl_Inventory WHERE InventoryID = ?";
                try (Connection conn = dbConnection.getConnection();
                     PreparedStatement checkStmt = conn.prepareStatement(checkStockQuery)) {
                    checkStmt.setInt(1, inventoryID);
                    ResultSet rs = checkStmt.executeQuery();
                    if (rs.next()) {
                        int currentStock = rs.getInt("StockLeft");
                        if (currentStock < quantityValue) {
                            JOptionPane.showMessageDialog(this, "Insufficient stock for item: " + item + ". Current stock: " + currentStock, "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                }
            }

            String insertQuery = "DECLARE @RepairDetailsID TABLE (RepairDetailsID INT); " +
                                "INSERT INTO Tbl_RepairDetails (InventoryID, RepairLogsID, Quantity, ServiceTypeID, PaymentMethodID, TotalAmount, DateOfPayment, PaymentStatus) " +
                                "OUTPUT INSERTED.RepairDetailsID INTO @RepairDetailsID " +
                                "VALUES (?, ?, ?, ?, ?, ?, ?, ?); " +
                                "SELECT RepairDetailsID FROM @RepairDetailsID;";
            int repairDetailsID;
            try (Connection conn = dbConnection.getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {
                pstmt.setInt(1, inventoryID);
                pstmt.setInt(2, repairLogsID);
                pstmt.setInt(3, quantityValue);
                pstmt.setInt(4, serviceTypeID);
                pstmt.setInt(5, paymentMethodID);
                pstmt.setDouble(6, totalAmount);
                pstmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
                pstmt.setString(8, paymentStatus);
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    repairDetailsID = rs.getInt("RepairDetailsID");
                } else {
                    throw new SQLException("Failed to retrieve RepairDetailsID.");
                }
            }

            updateInventoryStock(inventoryID, quantityValue);

            tableModel.addRow(new Object[]{
                repairDetailsID,
                repairLogsID,
                customerName,
                quantityValue,
                serviceType.isEmpty() ? "" : serviceType,
                item.isEmpty() ? "" : item,
                totalAmount
            });

            int rowCount = tableModel.getRowCount();
            if (rowCount > 0) {
                table.scrollRectToVisible(table.getCellRect(rowCount - 1, 0, true));
            }

            clearFields();
            JOptionPane pane = new JOptionPane("Record added successfully.", JOptionPane.INFORMATION_MESSAGE);
            JDialog dialog = pane.createDialog(this, "Success");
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
        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error adding record: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateRecordInTable() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a record to update.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String logId = logIdField.getText().trim();
        String quantity = quantityField.getText().trim();
        String serviceType = (String) serviceComboBox.getSelectedItem();
        String item = (String) itemComboBox.getSelectedItem();

        if (logId.isEmpty() || quantity.isEmpty() || (serviceType.isEmpty() && item.isEmpty())) {
            JOptionPane.showMessageDialog(this, "Please fill in LOG ID, QUANTITY, and at least one of SERVICE TYPE or AUTOMOTIVE ITEM.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to update this record?", "Confirm Update", JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
            try {
                int repairDetailsID = Integer.parseInt(getTableValue(selectedRow, 0));
                int repairLogsID = Integer.parseInt(logId);
                int serviceTypeID = getServiceTypeID(serviceType);
                int inventoryID = getInventoryID(item);
                int newQuantity = Integer.parseInt(quantity);
                int paymentMethodID = getDefaultPaymentMethodID();
                double totalAmount = calculateTotalAmount(quantity, serviceType, item);

                int oldQuantity = 0;
                int oldInventoryID = 0;
                String fetchQuery = "SELECT Quantity, InventoryID FROM Tbl_RepairDetails WHERE RepairDetailsID = ?";
                try (Connection conn = dbConnection.getConnection();
                     PreparedStatement fetchStmt = conn.prepareStatement(fetchQuery)) {
                    fetchStmt.setInt(1, repairDetailsID);
                    ResultSet rs = fetchStmt.executeQuery();
                    if (rs.next()) {
                        oldQuantity = rs.getInt("Quantity");
                        oldInventoryID = rs.getInt("InventoryID");
                    }
                }

                if (inventoryID != 0) {
                    String checkStockQuery = "SELECT StockLeft FROM Tbl_Inventory WHERE InventoryID = ?";
                    try (Connection conn = dbConnection.getConnection();
                         PreparedStatement checkStmt = conn.prepareStatement(checkStockQuery)) {
                        checkStmt.setInt(1, inventoryID);
                        ResultSet rs = checkStmt.executeQuery();
                        if (rs.next()) {
                            int currentStock = rs.getInt("StockLeft");
                            int stockAdjustment = (inventoryID == oldInventoryID) ? (newQuantity - oldQuantity) : newQuantity;
                            int stockAfterAdjustment = currentStock - stockAdjustment;
                            if (stockAfterAdjustment < 0) {
                                JOptionPane.showMessageDialog(this, "Insufficient stock for item: " + item + ". Current stock: " + currentStock, "Error", JOptionPane.ERROR_MESSAGE);
                                return;
                            }
                        }
                    }
                }

                String updateQuery = "UPDATE Tbl_RepairDetails SET RepairLogsID = ?, Quantity = ?, ServiceTypeID = ?, InventoryID = ?, PaymentMethodID = ?, TotalAmount = ?, DateOfPayment = ? WHERE RepairDetailsID = ?";
                try (Connection conn = dbConnection.getConnection();
                     PreparedStatement pstmt = conn.prepareStatement(updateQuery)) {
                    pstmt.setInt(1, repairLogsID);
                    pstmt.setInt(2, newQuantity);
                    pstmt.setInt(3, serviceTypeID);
                    pstmt.setInt(4, inventoryID);
                    pstmt.setInt(5, paymentMethodID);
                    pstmt.setDouble(6, totalAmount);
                    pstmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
                    pstmt.setInt(8, repairDetailsID);
                    pstmt.executeUpdate();
                }

                if (oldInventoryID != 0 && oldInventoryID != inventoryID) {
                    updateInventoryStock(oldInventoryID, -oldQuantity);
                }
                int quantityChange = (inventoryID == oldInventoryID) ? (newQuantity - oldQuantity) : newQuantity;
                updateInventoryStock(inventoryID, quantityChange);

                loadTableData();
                clearFields();
                JOptionPane pane = new JOptionPane("Record updated successfully.", JOptionPane.INFORMATION_MESSAGE);
                JDialog dialog = pane.createDialog(this, "Success");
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
            } catch (SQLException | NumberFormatException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error updating record: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteRecordFromTable() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a record to delete.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
            try {
                int repairDetailsID = Integer.parseInt(getTableValue(selectedRow, 0));

                int quantity = 0;
                int inventoryID = 0;
                String fetchQuery = "SELECT Quantity, InventoryID FROM Tbl_RepairDetails WHERE RepairDetailsID = ?";
                try (Connection conn = dbConnection.getConnection();
                     PreparedStatement fetchStmt = conn.prepareStatement(fetchQuery)) {
                    fetchStmt.setInt(1, repairDetailsID);
                    ResultSet rs = fetchStmt.executeQuery();
                    if (rs.next()) {
                        quantity = rs.getInt("Quantity");
                        inventoryID = rs.getInt("InventoryID");
                    }
                }

                String deleteQuery = "DELETE FROM Tbl_RepairDetails WHERE RepairDetailsID = ?";
                try (Connection conn = dbConnection.getConnection();
                     PreparedStatement pstmt = conn.prepareStatement(deleteQuery)) {
                    pstmt.setInt(1, repairDetailsID);
                    pstmt.executeUpdate();
                }

                if (inventoryID != 0) {
                    updateInventoryStock(inventoryID, -quantity);
                }

                loadTableData();
                clearFields();
                JOptionPane pane = new JOptionPane("Record deleted successfully.", JOptionPane.INFORMATION_MESSAGE);
                JDialog dialog = pane.createDialog(this, "Success");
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
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error deleting record: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void checkRecords() {
        String bottomLogId = bottomLogIdField.getText().trim();
        String quantity = quantityField.getText().trim();
        String serviceType = (String) serviceComboBox.getSelectedItem();
        String item = (String) itemComboBox.getSelectedItem();

        if (bottomLogId.isEmpty() && quantity.isEmpty() && serviceType.isEmpty() && item.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter at least one search criterion.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        StringBuilder query = new StringBuilder(
            "SELECT rd.RepairDetailsID, rd.RepairLogsID, c.FullName, rd.Quantity, st.ServiceName, i.ItemName, rd.TotalAmount " +
            "FROM Tbl_RepairDetails rd " +
            "INNER JOIN Tbl_Inventory i ON rd.InventoryID = i.InventoryID " +
            "INNER JOIN Tbl_ServiceType st ON rd.ServiceTypeID = st.ServiceTypeID " +
            "INNER JOIN Tbl_RepairLogs rl ON rd.RepairLogsID = rl.RepairLogsID " +
            "INNER JOIN Tbl_Customers c ON rl.CustomerID = c.CustomerID WHERE 1=1"
        );
        boolean hasCondition = false;

        if (!bottomLogId.isEmpty()) {
            query.append(" AND rd.RepairLogsID = ?");
            hasCondition = true;
        }
        if (!quantity.isEmpty()) {
            query.append(" AND rd.Quantity = ?");
            hasCondition = true;
        }
        if (!serviceType.isEmpty()) {
            query.append(" AND st.ServiceName = ?");
            hasCondition = true;
        }
        if (!item.isEmpty()) {
            query.append(" AND i.ItemName = ?");
            hasCondition = true;
        }

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query.toString())) {
            int paramIndex = 1;
            if (!bottomLogId.isEmpty()) pstmt.setInt(paramIndex++, Integer.parseInt(bottomLogId));
            if (!quantity.isEmpty()) pstmt.setInt(paramIndex++, Integer.parseInt(quantity));
            if (!serviceType.isEmpty()) pstmt.setString(paramIndex++, serviceType);
            if (!item.isEmpty()) pstmt.setString(paramIndex++, item);

            ResultSet rs = pstmt.executeQuery();
            tableModel.setRowCount(0);
            int matchCount = 0;
            while (rs.next()) {
                tableModel.addRow(new Object[]{
                    rs.getInt("RepairDetailsID"),
                    rs.getInt("RepairLogsID"),
                    rs.getString("FullName"),
                    rs.getInt("Quantity"),
                    rs.getString("ServiceName"),
                    rs.getString("ItemName"),
                    rs.getDouble("TotalAmount")
                });
                matchCount++;
            }

            if (matchCount == 0) {
                JOptionPane pane = new JOptionPane("No records found matching the criteria.", JOptionPane.INFORMATION_MESSAGE);
                JDialog dialog = pane.createDialog(this, "No Results");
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
        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error searching records: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshTable() {
        loadTableData();
        clearFields();
        JOptionPane pane = new JOptionPane("Table refreshed successfully.", JOptionPane.INFORMATION_MESSAGE);
        JDialog dialog = pane.createDialog(this, "Refreshed");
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

    private int getServiceTypeID(String serviceType) throws SQLException {
        if (serviceType.isEmpty()) return 0;
        String query = "SELECT ServiceTypeID FROM Tbl_ServiceType WHERE ServiceName = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, serviceType);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("ServiceTypeID");
            }
        }
        throw new SQLException("Service Type not found: " + serviceType);
    }

    private int getInventoryID(String item) throws SQLException {
        if (item.isEmpty()) return 0;
        String query = "SELECT InventoryID FROM Tbl_Inventory WHERE ItemName = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, item);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("InventoryID");
            }
        }
        throw new SQLException("Inventory Item not found: " + item);
    }

    private double calculateTotalAmount(String quantity, String serviceType, String item) throws SQLException {
        double totalAmount = 0.0;
        int quantityValue = Integer.parseInt(quantity);

        if (!item.isEmpty()) {
            int inventoryID = getInventoryID(item);
            String priceQuery = "SELECT UnitPrice FROM Tbl_Inventory WHERE InventoryID = ?";
            try (Connection conn = dbConnection.getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(priceQuery)) {
                pstmt.setInt(1, inventoryID);
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    double itemPrice = rs.getDouble("UnitPrice");
                    totalAmount = quantityValue * itemPrice;
                } else {
                    throw new SQLException("UnitPrice not found for item: " + item);
                }
            }
        }

        return totalAmount;
    }

    private void clearFields() {
        logIdField.setText("");
        quantityField.setText("");
        bottomLogIdField.setText("");
        serviceComboBox.setSelectedIndex(0);
        itemComboBox.setSelectedIndex(0);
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

        table.getColumnModel().getColumn(0).setPreferredWidth(100);
        table.getColumnModel().getColumn(1).setPreferredWidth(100);
        table.getColumnModel().getColumn(2).setPreferredWidth(200);
        table.getColumnModel().getColumn(3).setPreferredWidth(100);
        table.getColumnModel().getColumn(4).setPreferredWidth(150);
        table.getColumnModel().getColumn(5).setPreferredWidth(150);
        table.getColumnModel().getColumn(6).setPreferredWidth(150);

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

    @Override
    public void dispose() {
        super.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(adminrepairdetails::new);
    }
}