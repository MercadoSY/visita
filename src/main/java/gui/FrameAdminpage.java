package gui;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import static com.mongodb.client.model.Filters.eq;
import db.MongoConnection;
import java.awt.KeyboardFocusManager;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import org.bson.Document;

// Class para sa admin page. Dito yung mga log reports.
public class FrameAdminpage extends javax.swing.JFrame {
    
    // Declare Date Format para magamit sa pag create ng time and dates.
    SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM dd");

    
    /**
     * Creates a new FrameAdminpage, loads data from MongoDB.
     */
    public FrameAdminpage() {
        initComponents();
        setDatePicker();
        loadTable();
        setVisible(true);
    }

    /**
     * Fills the table with data from the MongoDB collection for the selected date.
     */
    public final void loadTable() {
        DefaultTableModel model = (DefaultTableModel) logsTable.getModel();
        model.setRowCount(0); // Reset muna yung table

        String selectedDate = (String) datePicker.getSelectedItem();
        if (selectedDate == null) {
            return; // Nothing to load if no date is selected
        }

        MongoCollection<Document> logsCollection = MongoConnection.getInstance().getLogsCollection();
        
        try (MongoCursor<Document> cursor = logsCollection.find(eq("Date", selectedDate)).iterator()) {
            while (cursor.hasNext()) {
                Document doc = cursor.next();
                String visitor = doc.getString("Fname") + " " + doc.getString("Mname") + " " + doc.getString("Lname");
                
                model.addRow(new Object[]{
                    doc.getString("Date"),
                    visitor,
                    doc.getString("Address"),
                    doc.getString("TimeIn"),
                    doc.getString("TimeOut"),
                    doc.getString("Purpose"),
                    doc.getString("Office")
                });
            }
        }
        
        // Add extra empty rows for better UI spacing
        for (int i = 0; i < 11; i++) {
            model.addRow(new Object[] {"", "", "", "", "", "", ""});
        }
    }
    
    /**
     * Populates the date picker ComboBox with distinct dates from the logs collection.
     */
    private void setDatePicker() {
        MongoCollection<Document> logsCollection = MongoConnection.getInstance().getLogsCollection();
        List<String> dates = logsCollection.distinct("Date", String.class).into(new ArrayList<>());
        
        // A more robust solution would store dates in a sortable format like YYYY-MM-DD.
        // For now, a simple alphabetical sort is applied.
        Collections.sort(dates);
        
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        dates.forEach(model::addElement);
        datePicker.setModel(model);

        String formattedDate = dateFormat.format(new Date());
        // Set the default selection to the current date if it exists in the list
        if (dates.contains(formattedDate)) {
            datePicker.setSelectedItem(formattedDate);
        } else if (!dates.isEmpty()) {
            // Otherwise, select the last available date
            datePicker.setSelectedIndex(dates.size() - 1);
        }
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        backButton = new javax.swing.JLabel();
        bannerTitle = new javax.swing.JLabel();
        bannerBG = new javax.swing.JLabel();
        datePicker = new javax.swing.JComboBox<>();
        txtBackground = new javax.swing.JButton();
        tableScroll = new javax.swing.JScrollPane();
        logsTable = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        mainPanel.setBackground(new java.awt.Color(255, 255, 255));
        mainPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                mainPanelMouseReleased(evt);
            }
        });
        mainPanel.setLayout(null);

        backButton.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.backButtonAlt)));
        backButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        backButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                backButtonMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                backButtonMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                BackButton(evt);
            }
        });
        mainPanel.add(backButton);
        backButton.setBounds(30, 30, 60, 60);

        bannerTitle.setFont(new java.awt.Font("Roboto", 1, 48)); // NOI18N
        bannerTitle.setForeground(new java.awt.Color(255, 255, 255));
        bannerTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        bannerTitle.setText("VISITOR LOGS");
        bannerTitle.setFocusable(false);
        mainPanel.add(bannerTitle);
        bannerTitle.setBounds(0, 0, 1100, 130);

        bannerBG.setBackground(gui.SetLooksAndFeels.themeColor);
        bannerBG.setFont(new java.awt.Font("Roboto", 1, 48)); // NOI18N
        bannerBG.setForeground(new java.awt.Color(255, 255, 255));
        bannerBG.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        bannerBG.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.formlogsBanner)));
        bannerBG.setOpaque(true);
        mainPanel.add(bannerBG);
        bannerBG.setBounds(0, 0, 1100, 130);

        datePicker.setBackground(gui.SetLooksAndFeels.themeColor);
        datePicker.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        datePicker.setForeground(new java.awt.Color(255, 255, 255));
        datePicker.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        datePicker.setBorder(null);
        datePicker.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        datePicker.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                datePickerActionPerformed(evt);
            }
        });
        mainPanel.add(datePicker);
        datePicker.setBounds(60, 170, 220, 30);

        txtBackground.setBackground(gui.SetLooksAndFeels.themeColor);
        txtBackground.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        txtBackground.setEnabled(false);
        txtBackground.setFocusPainted(false);
        txtBackground.setFocusable(false);
        txtBackground.setRequestFocusEnabled(false);
        txtBackground.setRolloverEnabled(false);
        mainPanel.add(txtBackground);
        txtBackground.setBounds(50, 160, 240, 50);

        logsTable.setBackground(new java.awt.Color(255, 255, 255));
        logsTable.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        logsTable.setForeground(new java.awt.Color(51, 51, 51));
        logsTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, "", null, "", "", "", ""}
            },
            new String [] {
                "Date", "Visitor", "Address", "Time-In", "Time-Out", "Purpose of Visit", "Office"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        class CenterRenderer extends DefaultTableCellRenderer {
            public CenterRenderer() {
                setHorizontalAlignment(JLabel.CENTER);
            }
        }

        CenterRenderer centerRenderer = new CenterRenderer();
        for(int x=0;x<logsTable.getColumnCount();x++){
            logsTable.getColumnModel().getColumn(x).setCellRenderer(centerRenderer);
        }
        logsTable.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        logsTable.setGridColor(new java.awt.Color(153, 153, 153));
        logsTable.setRowHeight(40);
        logsTable.setSelectionForeground(new java.awt.Color(255, 255, 255));
        logsTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        logsTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        logsTable.setShowGrid(true);
        logsTable.getTableHeader().setReorderingAllowed(false);
        tableScroll.setViewportView(logsTable);
        if (logsTable.getColumnModel().getColumnCount() > 0) {
            logsTable.getColumnModel().getColumn(0).setPreferredWidth(30);
            logsTable.getColumnModel().getColumn(1).setPreferredWidth(100);
            logsTable.getColumnModel().getColumn(2).setPreferredWidth(150);
            logsTable.getColumnModel().getColumn(3).setPreferredWidth(1);
            logsTable.getColumnModel().getColumn(4).setPreferredWidth(1);
            logsTable.getColumnModel().getColumn(5).setPreferredWidth(100);
            logsTable.getColumnModel().getColumn(6).setPreferredWidth(50);
        }

        mainPanel.add(tableScroll);
        tableScroll.setBounds(-10, 240, 1110, 470);
        tableScroll.getVerticalScrollBar().setUnitIncrement(16);

        getContentPane().add(mainPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1100, 700));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>                        

    private void formWindowOpened(java.awt.event.WindowEvent evt) {                                  
        SwingUtilities.invokeLater(() -> {
        KeyboardFocusManager.getCurrentKeyboardFocusManager().clearGlobalFocusOwner();
        });
    }                                 

    private void mainPanelMouseReleased(java.awt.event.MouseEvent evt) {                                        
        mainPanel.requestFocusInWindow();
        logsTable.clearSelection();
    }                                       

    private void BackButton(java.awt.event.MouseEvent evt) {                            
        FrameStartpage.main(null);
        dispose();
    }                           

    private void backButtonMouseEntered(java.awt.event.MouseEvent evt) {                                        
         backButton.setIcon(new javax.swing.ImageIcon(getClass().getResource(SetLooksAndFeels.backButtonAltHighlight)));
    }                                       

    private void backButtonMouseExited(java.awt.event.MouseEvent evt) {                                       
         backButton.setIcon(new javax.swing.ImageIcon(getClass().getResource(SetLooksAndFeels.backButtonAlt)));
    }                                      

    private void datePickerActionPerformed(java.awt.event.ActionEvent evt) {                                           
        // When a new date is selected, simply reload the table with data for that date.
        loadTable();
    }                                          
        
    // Variables declaration - do not modify                     
    private javax.swing.JLabel backButton;
    private javax.swing.JLabel bannerBG;
    private javax.swing.JLabel bannerTitle;
    private javax.swing.JComboBox<String> datePicker;
    private javax.swing.JTable logsTable;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JScrollPane tableScroll;
    private javax.swing.JButton txtBackground;
    // End of variables declaration                   
}