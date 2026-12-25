package project;

import java.awt.*;
import javax.swing.*;
import java.io.File;
import java.awt.BasicStroke;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import javax.swing.BorderFactory;
import javax.swing.SwingConstants;
import java.sql.*;
import java.text.SimpleDateFormat;

public class repairdetails extends JFrame {
    private Content content;
    private int repairLogId;
    private DatabaseConnection dbConnection;

    public repairdetails(int repairLogId) {
        this.repairLogId = repairLogId;
        setTitle("Java Garage - Customer Repair Details");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        dbConnection = new DatabaseConnection();

        content = new Content();

        JPanel customPanel = content.getPanel();
        JPanel outerPanel = new JPanel(new BorderLayout());
        outerPanel.setBackground(new Color(245, 245, 245));
        outerPanel.add(customPanel, BorderLayout.CENTER);
        outerPanel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        JDialog dialog = new JDialog(this, "Service Details", true);
        dialog.setUndecorated(true);

        CustomButton closeButton = new CustomButton("CLOSE");
        Font buttonFont = content.loadPanelFont("src/project/BaiJamjuree-Regular.ttf", 18f);
        closeButton.setFont(buttonFont.deriveFont(Font.BOLD, 16f));
        closeButton.setBackground(new Color(220, 53, 69));
        closeButton.setForeground(Color.WHITE);
        closeButton.setBorderColor(new Color(200, 35, 51));
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeButton.setPreferredSize(new Dimension(120, 45));

        closeButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                closeButton.setBackground(new Color(200, 35, 51));
                closeButton.setBorderColor(new Color(180, 30, 45));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                closeButton.setBackground(new Color(220, 53, 69));
                closeButton.setBorderColor(new Color(200, 35, 51));
            }
        });

        closeButton.addActionListener(e -> dialog.dispose());

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        bottomPanel.setBackground(new Color(245, 245, 245));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        bottomPanel.add(closeButton);

        JPanel dialogContent = new JPanel(new BorderLayout());
        dialogContent.setBackground(Color.WHITE);
        dialogContent.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        dialogContent.add(outerPanel, BorderLayout.CENTER);
        dialogContent.add(bottomPanel, BorderLayout.SOUTH);

        dialog.getContentPane().add(dialogContent);
        dialog.pack();
        dialog.setLocationRelativeTo(null);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setVisible(true);
    }

    class CustomButton extends JButton {
        private Color borderColor;

        public CustomButton(String text) {
            super(text);
            this.borderColor = new Color(200, 35, 51);
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setOpaque(false);
            setForeground(Color.WHITE);
            setFont(new Font("Arial", Font.BOLD, 16));
        }

        public void setBorderColor(Color color) {
            this.borderColor = color;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            super.paintComponent(g);
            g2.dispose();
        }

        @Override
        protected void paintBorder(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            g2.dispose();
        }
    }

    class Content {
        private JPanel panel;
        private JPanel innerPanel;
        private JLabel titleLabel;
        private JPanel separatorPanel;
        private JPanel detailsPanel;
        private Font customFont;
        private Font titleLabelFont;
        private Font placeholdertext;

        public Content() {
            titleLabelFont = loadPanelFont("src/project/Saved by Zero Rg.otf", 48);
            customFont = loadPanelFont("src/project/navbarfont.otf", 22);
            placeholdertext = loadPanelFont("src/project/Cocogoose-Pro-Ultralight-trial.ttf", 18);

            panel = new JPanel();
            panel.setLayout(new GridBagLayout());
            panel.setBackground(Color.WHITE);
            panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
                BorderFactory.createEmptyBorder(20, 30, 20, 30)
            ));

            innerPanel = new JPanel();
            innerPanel.setLayout(new BoxLayout(innerPanel, BoxLayout.Y_AXIS));
            innerPanel.setBackground(Color.WHITE);
            innerPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

            titleLabel = new JLabel("SERVICE DETAILS", SwingConstants.CENTER);
            titleLabel.setFont(titleLabelFont);
            titleLabel.setForeground(new Color(200, 40, 40));
            titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            separatorPanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.setColor(new Color(180, 180, 180));
                    g2d.setStroke(new BasicStroke(1));
                    g2d.drawLine(0, getHeight() / 2, getWidth(), getHeight() / 2);
                }
            };
            separatorPanel.setOpaque(false);
            separatorPanel.setPreferredSize(new Dimension(600, 10));
            separatorPanel.setMaximumSize(new Dimension(600, 10));
            separatorPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

            detailsPanel = createDetailsPanel();
            detailsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

            innerPanel.add(Box.createVerticalGlue());
            innerPanel.add(titleLabel);
            innerPanel.add(Box.createVerticalStrut(20));
            innerPanel.add(separatorPanel);
            innerPanel.add(Box.createVerticalStrut(40));
            innerPanel.add(detailsPanel);
            innerPanel.add(Box.createVerticalStrut(40));
            innerPanel.add(Box.createVerticalGlue());

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.weightx = 1.0;
            gbc.weighty = 1.0;
            gbc.anchor = GridBagConstraints.CENTER;
            panel.add(innerPanel, gbc);
        }

        private JPanel createDetailsPanel() {
            JPanel panel = new JPanel(new GridBagLayout());
            panel.setBackground(Color.WHITE);
            panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(10, 15, 10, 15);
            gbc.anchor = GridBagConstraints.WEST;

            String item1 = "N/A";
            String quantity1 = "0";
            String unitPrice1 = "₱0.00";
            String item2 = "N/A";
            String quantity2 = "0";
            String unitPrice2 = "₱0.00";
            String dateValue = "Not Set";
            String serviceValue = "N/A";
            String paymentStatusValue = "Not Set";
            String modeOfPaymentValue = "N/A";
            String totalValue = "₱0.00";

            try (Connection conn = dbConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(
                     "SELECT i.ItemName AS [Item], rd.Quantity, i.UnitPrice, rd.TotalAmount AS [Total Amount], " +
                     "rl.DateOfDiagnosis AS [Date of Repair], rd.DateOfPayment, st.ServiceName AS [Service Type], " +
                     "rd.PaymentStatus AS [Payment Status], pm.MethodName AS [Mode of Payment] " +
                     "FROM Tbl_RepairDetails rd " +
                     "INNER JOIN Tbl_RepairLogs rl ON rd.RepairLogsID = rl.RepairLogsID " +
                     "INNER JOIN Tbl_Inventory i ON rd.InventoryID = i.InventoryID " +
                     "INNER JOIN Tbl_ServiceType st ON rd.ServiceTypeID = st.ServiceTypeID " +
                     "INNER JOIN Tbl_PaymentMethod pm ON rd.PaymentMethodID = pm.PaymentMethodID " +
                     "WHERE rd.RepairLogsID = ?")) {
                stmt.setInt(1, repairLogId);
                ResultSet rs = stmt.executeQuery();

                if (!rs.next()) {
                    System.err.println("No repair details found for RepairLogsID: " + repairLogId);
                    JOptionPane.showMessageDialog(
                        panel,
                        "No repair details found for Repair Log ID: " + repairLogId,
                        "Data Not Found",
                        JOptionPane.WARNING_MESSAGE
                    );
                } else {
                    int rowCount = 0;
                    do {
                        item1 = rs.getString("Item") != null ? rs.getString("Item") : "N/A";
                        quantity1 = String.valueOf(rs.getInt("Quantity"));
                        unitPrice1 = "₱" + String.format("%.2f", rs.getFloat("UnitPrice"));
                        totalValue = "₱" + String.format("%.2f", rs.getFloat("Total Amount"));
                        dateValue = rs.getTimestamp("DateOfPayment") != null ? new SimpleDateFormat("yyyy-MM-dd").format(rs.getTimestamp("DateOfPayment")) : "Not Set";
                        serviceValue = rs.getString("Service Type") != null ? rs.getString("Service Type") : "N/A";
                        paymentStatusValue = rs.getString("Payment Status") != null ? rs.getString("Payment Status") : "Not Set";
                        modeOfPaymentValue = rs.getString("Mode of Payment") != null ? rs.getString("Mode of Payment") : "N/A";
                        rowCount++;

                        if (rs.next() && rowCount < 2) {
                            item2 = rs.getString("Item") != null ? rs.getString("Item") : "N/A";
                            quantity2 = String.valueOf(rs.getInt("Quantity"));
                            unitPrice2 = "₱" + String.format("%.2f", rs.getFloat("UnitPrice"));
                            rowCount++;
                        }
                    } while (rs.next() && rowCount < 2);
                }
            } catch (SQLException e) {
                System.err.println("Error fetching repair details from database: " + e.getMessage());
                JOptionPane.showMessageDialog(
                    panel,
                    "Error loading repair details from the database: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }

            JLabel itemHeader = new JLabel("ITEM");
            itemHeader.setFont(customFont.deriveFont(Font.BOLD, 20f));
            itemHeader.setForeground(new Color(50, 50, 50));
            gbc.gridx = 0;
            gbc.gridy = 0;
            panel.add(itemHeader, gbc);

            JLabel quantityHeader = new JLabel("QUANTITY");
            quantityHeader.setFont(customFont.deriveFont(Font.BOLD, 20f));
            quantityHeader.setForeground(new Color(50, 50, 50));
            gbc.gridx = 1;
            panel.add(quantityHeader, gbc);

            JLabel unitPriceHeader = new JLabel("UNIT PRICE");
            unitPriceHeader.setFont(customFont.deriveFont(Font.BOLD, 20f));
            unitPriceHeader.setForeground(new Color(50, 50, 50));
            gbc.gridx = 2;
            panel.add(unitPriceHeader, gbc);

            JLabel item1Label = new JLabel(item1);
            item1Label.setFont(placeholdertext);
            item1Label.setForeground(new Color(80, 80, 80));
            gbc.gridx = 0;
            gbc.gridy = 1;
            panel.add(item1Label, gbc);

            JLabel quantity1Label = new JLabel(quantity1);
            quantity1Label.setFont(placeholdertext);
            quantity1Label.setForeground(new Color(80, 80, 80));
            gbc.gridx = 1;
            gbc.anchor = GridBagConstraints.CENTER;
            panel.add(quantity1Label, gbc);

            JLabel unitPrice1Label = new JLabel(unitPrice1);
            unitPrice1Label.setFont(placeholdertext);
            unitPrice1Label.setForeground(new Color(80, 80, 80));
            gbc.gridx = 2;
            panel.add(unitPrice1Label, gbc);

            JLabel item2Label = new JLabel(item2);
            item2Label.setFont(placeholdertext);
            item2Label.setForeground(new Color(80, 80, 80));
            gbc.gridx = 0;
            gbc.gridy = 2;
            panel.add(item2Label, gbc);

            JLabel quantity2Label = new JLabel(quantity2);
            quantity2Label.setFont(placeholdertext);
            quantity2Label.setForeground(new Color(80, 80, 80));
            gbc.gridx = 1;
            gbc.anchor = GridBagConstraints.CENTER;
            panel.add(quantity2Label, gbc);

            JLabel unitPrice2Label = new JLabel(unitPrice2);
            unitPrice2Label.setFont(placeholdertext);
            unitPrice2Label.setForeground(new Color(80, 80, 80));
            gbc.gridx = 2;
            panel.add(unitPrice2Label, gbc);

            JPanel verticalSeparator = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.setColor(new Color(200, 200, 200));
                    g2d.setStroke(new BasicStroke(1));
                    g2d.drawLine(getWidth() / 2, 0, getWidth() / 2, getHeight());
                }
            };
            verticalSeparator.setOpaque(false);
            verticalSeparator.setPreferredSize(new Dimension(2, 400));
            gbc.gridx = 3;
            gbc.gridy = 0;
            gbc.gridheight = 8;
            gbc.insets = new Insets(0, 40, 0, 40);
            panel.add(verticalSeparator, gbc);

            gbc.gridheight = 1;
            gbc.anchor = GridBagConstraints.WEST;
            gbc.gridx = 4;
            gbc.gridy = 0;
            gbc.insets = new Insets(10, 15, 10, 15);

            JLabel dateLabel = new JLabel("DATE OF PAYMENT");
            dateLabel.setFont(customFont.deriveFont(Font.BOLD, 20f));
            dateLabel.setForeground(new Color(50, 50, 50));
            panel.add(dateLabel, gbc);

            gbc.gridy = 1;
            JLabel dateValueLabel = new JLabel(dateValue);
            dateValueLabel.setFont(placeholdertext);
            dateValueLabel.setForeground(new Color(80, 80, 80));
            panel.add(dateValueLabel, gbc);

            gbc.gridy = 2;
            JLabel serviceLabel = new JLabel("SERVICE TYPE");
            serviceLabel.setFont(customFont.deriveFont(Font.BOLD, 20f));
            serviceLabel.setForeground(new Color(50, 50, 50));
            panel.add(serviceLabel, gbc);

            gbc.gridy = 3;
            JLabel serviceValueLabel = new JLabel(serviceValue);
            serviceValueLabel.setFont(placeholdertext);
            dateValueLabel.setForeground(new Color(80, 80, 80));
            panel.add(serviceValueLabel, gbc);

            gbc.gridy = 4;
            JLabel paymentStatusLabel = new JLabel("PAYMENT STATUS");
            paymentStatusLabel.setFont(customFont.deriveFont(Font.BOLD, 20f));
            paymentStatusLabel.setForeground(new Color(50, 50, 50));
            panel.add(paymentStatusLabel, gbc);

            gbc.gridy = 5;
            JLabel paymentStatusValueLabel = new JLabel(paymentStatusValue);
            paymentStatusValueLabel.setFont(placeholdertext);
            paymentStatusValueLabel.setForeground(new Color(80, 80, 80));
            panel.add(paymentStatusValueLabel, gbc);

            gbc.gridy = 6;
            JLabel modeOfPaymentLabel = new JLabel("MODE OF PAYMENT");
            modeOfPaymentLabel.setFont(customFont.deriveFont(Font.BOLD, 20f));
            modeOfPaymentLabel.setForeground(new Color(50, 50, 50));
            panel.add(modeOfPaymentLabel, gbc);

            gbc.gridy = 7;
            JLabel modeOfPaymentValueLabel = new JLabel(modeOfPaymentValue);
            modeOfPaymentValueLabel.setFont(placeholdertext);
            modeOfPaymentValueLabel.setForeground(new Color(80, 80, 80));
            panel.add(modeOfPaymentValueLabel, gbc);

            gbc.anchor = GridBagConstraints.WEST;
            gbc.gridx = 0;
            gbc.gridy = 3;
            gbc.gridwidth = 3;
            gbc.insets = new Insets(40, 15, 10, 15);
            JLabel totalLabel = new JLabel("TOTAL AMOUNT");
            totalLabel.setFont(customFont.deriveFont(Font.BOLD, 20f));
            totalLabel.setForeground(new Color(50, 50, 50));
            panel.add(totalLabel, gbc);

            gbc.gridy = 4;
            gbc.insets = new Insets(0, 15, 0, 15);
            JLabel totalValueLabel = new JLabel(totalValue);
            totalValueLabel.setFont(placeholdertext.deriveFont(Font.BOLD, 18f));
            totalValueLabel.setForeground(new Color(200, 40, 40));
            panel.add(totalValueLabel, gbc);

            return panel;
        }

        private Font loadPanelFont(String fontFileName, float size) {
            try {
                File fontFile = new File(fontFileName); if (!fontFile.isFile()) return new Font("SansSerif", Font.BOLD, Math.round(size));
                Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);
                GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
                ge.registerFont(font);
                return font.deriveFont(Font.PLAIN, size);
            } catch (Exception e) {
                System.err.println("Error loading font: " + e.getMessage());
                return new Font("SansSerif", Font.PLAIN, (int) size);
            }
        }

        public JPanel getPanel() {
            return panel;
        }
    }
}