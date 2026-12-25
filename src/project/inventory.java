package project;

import java.awt.*;
import java.awt.event.*;
import java.awt.Graphics2D;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.*;

class inventory extends JFrame {
    private Navbar navbar;
    private InventoryPanel inventoryPanel;
    private static DefaultTableModel sharedModel;
    private DatabaseConnection dbConnection; // Add DatabaseConnection instance

    static {
        String[] columnNames = {"INVENTORY ID", "AUTOMOTIVE ITEM NAME", "UNIT PRICE", "STOCK LEFT", "AVAILABILITY STATUS"};
        sharedModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        // Load data from database on class initialization
        // Note: We can't call loadFromDatabase here because dbConnection isn't initialized yet.
        // We'll move the initial load to the constructor.
    }

    public static DefaultTableModel getSharedModel() {
        return sharedModel;
    }

    private void loadFromDatabase() {
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT InventoryID, ItemName, UnitPrice, StockLeft, AvailabilityStatus FROM Tbl_Inventory")) {
            sharedModel.setRowCount(0); // Clear existing data
            while (rs.next()) {
                sharedModel.addRow(new Object[]{
                    String.valueOf(rs.getInt("InventoryID")),
                    rs.getString("ItemName"),
                    "₱" + String.format("%.2f", rs.getFloat("UnitPrice")),
                    rs.getInt("StockLeft"),
                    rs.getString("AvailabilityStatus")
                });
            }
            System.out.println("Loaded " + sharedModel.getRowCount() + " rows from database.");
        } catch (SQLException e) {
            System.err.println("Error loading from database: " + e.getMessage());
            loadDefaultData();
        }
    }

    private void loadDefaultData() {
        sharedModel.setRowCount(0);
        Object[][] defaultData = {
            {"4001", "Brake Fluid (1L)", "₱400.00", 50, "Available"},
            {"4002", "Brake Cleaner Spray (500mL)", "₱250.00", 40, "Available"},
            {"4003", "Inspection Tools", "₱700.00", 5, "Available"},
            {"4004", "Oil Filter", "₱400.00", 45, "Available"},
            {"4005", "Air Filter", "₱500.00", 20, "Available"},
            {"4006", "Brake Pads (Set)", "₱1000.00", 30, "Available"},
            {"4007", "Shock Absorber (Each)", "₱2500.00", 10, "Available"},
            {"4008", "Clutch Fluid (1L)", "₱400.00", 45, "Available"},
            {"4009", "Brake Rotor (Each)", "₱2000.00", 8, "Available"},
            {"4010", "Tires (Each)", "₱4000.00", 4, "Available"},
            {"4011", "Camber Adjustment Kit", "₱2500.00", 5, "Available"},
            {"4012", "Strut Bar", "₱3000.00", 3, "Available"},
            {"4013", "Lowering Springs (Set)", "₱6000.00", 2, "Available"},
            {"4014", "Chassis Reinforcement Kit", "₱3500.00", 1, "Available"},
            {"4015", "Polyurethane Bushings (Set)", "₱2000.00", 0, "Out of Stock"}
        };
        for (Object[] row : defaultData) {
            sharedModel.addRow(row);
        }
        System.out.println("Loaded default data.");
    }

    public inventory() {
        setTitle("Java Garage - Customer Inventory");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // Initialize DatabaseConnection
        dbConnection = new DatabaseConnection();

        navbar = new Navbar();
        inventoryPanel = new InventoryPanel();

        setLayout(new BorderLayout());
        add(navbar.getPanel(), BorderLayout.NORTH);
        add(inventoryPanel.getPanel(), BorderLayout.CENTER);

        // Load initial data from the database
        loadFromDatabase();

        // Refresh table on opening
        SwingUtilities.invokeLater(() -> {
            inventoryPanel.refreshTable();
        });

        setVisible(true);
    }

    class Navbar {
        private JPanel panel;
        private JButton servicesButton;
        private JLabel logoLabel;
        private JButton servicesButton2;
        private JButton repairLogsButton;
        private Font navbarFont;

        public Navbar() {
            navbarFont = loadnavbarFont("src/project/Saved by Zero Rg.otf", 20);

            panel = new JPanel();
            panel.setBackground(Color.RED);
            panel.setBounds(0, 0, 0, 100);
            panel.setPreferredSize(new Dimension(0, 100));
            panel.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 0));

            try {
                ImageIcon logoIcon = new ImageIcon("logo.png");
                Image scaledImage = logoIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
                logoIcon = new ImageIcon(scaledImage);
                logoLabel = new JLabel(logoIcon);
                logoLabel.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 500));
            } catch (Exception e) {
                System.err.println("Error loading logo: " + e.getMessage());
                logoLabel = new JLabel("Logo");
            }

            logoLabel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    new MainWindow();
                    inventory.this.dispose();
                }
            });

            servicesButton = new JButton("HOME");
            servicesButton.setForeground(Color.WHITE);
            servicesButton.setFont(navbarFont);
            servicesButton.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 20));
            servicesButton.setContentAreaFilled(false);
            servicesButton.setFocusPainted(false);

            servicesButton2 = new JButton("SERVICES");
            servicesButton2.setForeground(Color.WHITE);
            servicesButton2.setFont(navbarFont);
            servicesButton2.setBorder(BorderFactory.createEmptyBorder(10, 40, 0, 20));
            servicesButton2.setContentAreaFilled(false);
            servicesButton2.setFocusPainted(false);

            repairLogsButton = new JButton("REPAIR LOGS");
            repairLogsButton.setForeground(Color.WHITE);
            repairLogsButton.setFont(navbarFont);
            repairLogsButton.setBorder(BorderFactory.createEmptyBorder(10, 40, 0, 40));
            repairLogsButton.setContentAreaFilled(false);
            repairLogsButton.setFocusPainted(false);

            servicesButton.addActionListener(e -> {
                new MainWindow();
                inventory.this.dispose();
            });

            servicesButton2.addActionListener(e -> {
                new customerservice();
                inventory.this.dispose();
            });

            repairLogsButton.addActionListener(e -> {
                new MainWindow();
                inventory.this.dispose();
            });

            addHoverEffect(servicesButton);
            addHoverEffect(servicesButton2);
            addHoverEffect(repairLogsButton);

            panel.add(logoLabel);
            panel.add(Box.createHorizontalStrut(390));
            panel.add(servicesButton);
            panel.add(servicesButton2);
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

    class InventoryPanel {
        private JPanel panel;
        private JTable table;
        private CustomButton refreshButton;
        private JLabel titleLabel;
        private Font PanelFont;

        private Color tableLineColor = Color.BLACK;
        private int tableLineWeight = 1;
        private Color tableHeaderColor = Color.decode("#960000");
        private Color tableHeaderTextColor = Color.WHITE;

        public InventoryPanel() {
            PanelFont = loadPanelFont("src/project/Saved by Zero Rg.otf", 55);

            panel = new JPanel(new BorderLayout());
            panel.setBackground(Color.WHITE);

            titleLabel = new JLabel("INVENTORY", SwingConstants.CENTER);
            titleLabel.setFont(PanelFont);
            titleLabel.setForeground(Color.RED);
            titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
            panel.add(titleLabel, BorderLayout.NORTH);

            TableModel customerModel = new CustomerTableModel(getSharedModel());
            table = new JTable(customerModel);
            customizeTable();

            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            scrollPane.setBackground(Color.WHITE);
            scrollPane.getViewport().setBackground(Color.WHITE);
            panel.add(scrollPane, BorderLayout.CENTER);

            JPanel buttonPanel = new JPanel();
            buttonPanel.setBackground(Color.WHITE);
            buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 35, 0));

            refreshButton = new CustomButton("REFRESH");
            customizeRefreshButton();
            buttonPanel.add(refreshButton);

            panel.add(buttonPanel, BorderLayout.SOUTH);
        }

        private void refreshTable() {
            loadFromDatabase(); // Reload from database
            ((CustomerTableModel) table.getModel()).fireTableDataChanged();
            table.revalidate();
            table.repaint();
            System.out.println("Table refreshed with " + sharedModel.getRowCount() + " rows.");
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
            table.setRowHeight(80);
            table.setFont(new Font("Arial", Font.PLAIN, 20));
            table.setBackground(Color.WHITE);
            table.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

            JTableHeader header = table.getTableHeader();
            header.setBackground(tableHeaderColor);
            header.setForeground(tableHeaderTextColor);
            header.setFont(new Font("Arial", Font.BOLD, 24));
            header.setPreferredSize(new Dimension(header.getPreferredSize().width, 60));

            table.getColumnModel().getColumn(0).setPreferredWidth(200);
            table.getColumnModel().getColumn(1).setPreferredWidth(100);
            table.getColumnModel().getColumn(2).setPreferredWidth(80);
            table.getColumnModel().getColumn(3).setPreferredWidth(120);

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

        private void customizeRefreshButton() {
            refreshButton.setFont(new Font("Arial", Font.BOLD, 17));
            refreshButton.setBackground(Color.RED);
            refreshButton.setForeground(Color.WHITE);
            refreshButton.setOpaque(false);
            refreshButton.setContentAreaFilled(false);
            refreshButton.setBorderPainted(false);
            refreshButton.setFocusPainted(false);
            refreshButton.setPreferredSize(new Dimension(120, 40));

            refreshButton.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    refreshButton.setBackground(Color.decode("#960000"));
                    refreshButton.setForeground(Color.WHITE);
                    refreshButton.setBorderColor(Color.decode("#960000"));
                    refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    refreshButton.setBackground(Color.RED);
                    refreshButton.setForeground(Color.WHITE);
                    refreshButton.setBorderColor(Color.RED);
                    refreshButton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                }
            });

            refreshButton.addActionListener(e -> {
                refreshTable();
                JOptionPane optionPane = new JOptionPane(
                    "Table updated successfully!",
                    JOptionPane.INFORMATION_MESSAGE
                );
                JDialog dialog = optionPane.createDialog(panel, "Inventory Update");
                dialog.setModal(false);
                dialog.setVisible(true);
                Timer timer = new Timer(1500, event -> {
                    dialog.setVisible(false);
                    dialog.dispose();
                });
                timer.setRepeats(false);
                timer.start();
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

    class CustomerTableModel extends AbstractTableModel {
        private final DefaultTableModel sharedModel;
        private final String[] columnNames = {"AUTOMOTIVE ITEM NAME", "UNIT PRICE", "STOCK LEFT", "AVAILABILITY STATUS"};
        private final int[] columnMapping = {1, 2, 3, 4};

        public CustomerTableModel(DefaultTableModel sharedModel) {
            this.sharedModel = sharedModel;
            sharedModel.addTableModelListener(e -> {
                System.out.println("Table model changed. Notifying customer table.");
                fireTableDataChanged();
            });
        }

        @Override
        public int getRowCount() {
            return sharedModel.getRowCount();
        }

        @Override
        public int getColumnCount() {
            return columnNames.length;
        }

        @Override
        public String getColumnName(int column) {
            return columnNames[column];
        }

        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            return sharedModel.getValueAt(rowIndex, columnMapping[columnIndex]);
        }

        @Override
        public boolean isCellEditable(int rowIndex, int columnIndex) {
            return false;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            inventory inventory = new inventory();
            inventory.inventoryPanel.setTableLineColor(Color.BLACK);
            inventory.inventoryPanel.setTableLineWeight(2);
        });
    }
}