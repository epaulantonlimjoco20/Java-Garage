package project;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.event.*;
import java.io.File;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

class riperlogs extends JFrame {
    private Navbar navbar;
    private RepairLogsPanel repairLogsPanel;
    private int customerId;
    private DatabaseConnection dbConnection; // Add DatabaseConnection instance

    public riperlogs(int customerId) {
        this.customerId = customerId;
        setTitle("Java Garage - Customer Repair Logs");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        dbConnection = new DatabaseConnection(); // Initialize DatabaseConnection

        navbar = new Navbar();
        repairLogsPanel = new RepairLogsPanel();

        setLayout(new BorderLayout());
        add(navbar.getPanel(), BorderLayout.NORTH);
        add(repairLogsPanel.getPanel(), BorderLayout.CENTER);

        setVisible(true);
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
                logoLabel.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 500));
            } catch (Exception e) {
                System.err.println("Error loading logo: " + e.getMessage());
                logoLabel = new JLabel("Logo");
            }

            logoLabel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    new MainWindow();
                    riperlogs.this.dispose();
                }
            });

            servicesButton = new JButton("HOME");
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

            repairLogsButton = new JButton("SERVICES");
            repairLogsButton.setForeground(Color.WHITE);
            repairLogsButton.setFont(navbarFont);
            repairLogsButton.setBorder(BorderFactory.createEmptyBorder(10, 40, 0, 20));
            repairLogsButton.setContentAreaFilled(false);
            repairLogsButton.setFocusPainted(false);

            servicesButton.addActionListener(e -> {
                new MainWindow();
                riperlogs.this.dispose();
            });

            inventoryButton.addActionListener(e -> {
                new inventory();
                riperlogs.this.dispose();
            });

            repairLogsButton.addActionListener(e -> {
                new customerservice();
                riperlogs.this.dispose();
            });

            addHoverEffect(servicesButton);
            addHoverEffect(inventoryButton);
            addHoverEffect(repairLogsButton);

            panel.add(logoLabel);
            panel.add(Box.createHorizontalStrut(335));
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

    class RepairLogsPanel {
        private JPanel panel;
        private JTable table;
        private CustomButton refreshButton;
        private JLabel titleLabel;
        private Font PanelFont;
        private List<Integer> repairLogIds; // Store RepairLogsID for each row

        private Color tableLineColor = Color.BLACK;
        private int tableLineWeight = 1;
        private Color tableHeaderColor = Color.decode("#960000");
        private Color tableHeaderTextColor = Color.WHITE;

        public RepairLogsPanel() {
            repairLogIds = new ArrayList<>();
            PanelFont = loadPanelFont("src/project/Saved by Zero Rg.otf", 55);

            panel = new JPanel(new BorderLayout());
            panel.setBackground(Color.WHITE);

            titleLabel = new JLabel("REPAIR LOGS", SwingConstants.CENTER);
            titleLabel.setFont(PanelFont);
            titleLabel.setForeground(Color.RED);
            titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
            panel.add(titleLabel, BorderLayout.NORTH);

            table = new JTable();
            loadTableData();

            table.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (e.getClickCount() == 2) {
                        int selectedRow = table.getSelectedRow();
                        if (selectedRow >= 0 && selectedRow < repairLogIds.size()) {
                            int repairLogId = repairLogIds.get(selectedRow);
                            new repairdetails(repairLogId);
                        }
                    }
                }
            });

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

        private void loadTableData() {
            String[] columnNames = {"CAR BRAND", "MODEL", "DATE OF DIAGNOSIS", "REPAIR STATUS"};
            DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            repairLogIds.clear(); // Clear previous IDs

            try (Connection conn = dbConnection.getConnection(); // Use DatabaseConnection
                 PreparedStatement stmt = conn.prepareStatement(
                     "SELECT RepairLogsID, CarBrand, Model, DateOfDiagnosis, Status FROM Tbl_RepairLogs WHERE CustomerID = ?")) {
                stmt.setInt(1, customerId);
                ResultSet rs = stmt.executeQuery();

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

                while (rs.next()) {
                    repairLogIds.add(rs.getInt("RepairLogsID"));
                    Object[] row = {
                        rs.getString("CarBrand"),
                        rs.getString("Model"),
                        rs.getTimestamp("DateOfDiagnosis") != null ? sdf.format(rs.getTimestamp("DateOfDiagnosis")) : "N/A",
                        rs.getString("Status")
                    };
                    model.addRow(row);
                }
            } catch (SQLException ex) {
                System.err.println("Database error: " + ex.getMessage());
                JOptionPane.showMessageDialog(
                    panel,
                    "Error loading repair logs from the database: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }

            table.setModel(model);
            customizeTable();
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
                loadTableData();
                JOptionPane optionPane = new JOptionPane(
                    "Table updated successfully!",
                    JOptionPane.INFORMATION_MESSAGE
                );
                JDialog dialog = optionPane.createDialog(panel, "Repair Logs Update");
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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            riperlogs riperlogs = new riperlogs(1001);
            riperlogs.repairLogsPanel.setTableLineColor(Color.BLACK);
            riperlogs.repairLogsPanel.setTableLineWeight(2);
            riperlogs.repairLogsPanel.setTableHeaderColor(new Color(150, 0, 0));
        });
    }
}