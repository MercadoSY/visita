package gui;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.UpdateResult;
import db.MongoConnection;
import static gui.SetLooksAndFeels.LooksAndFeels;
import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import org.bson.Document;
import org.bson.conversions.Bson;

public class FrameStartpage extends javax.swing.JFrame {
    // Declare lang ng variables para magamit within this class.
    private DialogInform dialog;
    private String password;
    private String firstName;
    private String middleName;
    private String lastName;
    private String address;
    private String purpose;
    private String office;
    private String ID;
            
    // Create yung GUI
    public FrameStartpage() {
        initComponents();
    }

    /**
     * Resets all input fields to their default placeholder state.
     */
    private void setBackPage() {
        Panels.setSelectedIndex(0);
        TimeIn_FnameField.setText("First Name");
        TimeIn_MnameField.setText("Middle Name");
        TimeIn_LnameField.setText("Last Name");
        TimeIn_FnameField.setForeground(Color.gray);
        TimeIn_MnameField.setForeground(Color.gray);
        TimeIn_LnameField.setForeground(Color.gray);
        TimeIn_addressField.setText("Address");
        TimeIn_addressField.setForeground(Color.gray);
        TimeIn_purposeField.setText("Purpose of visit");
        TimeIn_purposeField.setForeground(Color.gray);
        TimeIn_officeField.setText("Office");
        TimeIn_officeField.setForeground(Color.gray);
        TimeOut_FnameField.setText("First Name");
        TimeOut_MnameField.setText("Middle Name");
        TimeOut_LnameField.setText("Last Name");
        TimeOut_FnameField.setForeground(Color.gray);
        TimeOut_MnameField.setForeground(Color.gray);
        TimeOut_LnameField.setForeground(Color.gray);
        Admin_IDField.setText("ID");
        Admin_IDField.setForeground(Color.gray);
        Admin_passwordField.setText("Password");
        Admin_passwordField.setEchoChar((char) 0);
        Admin_passwordField.setForeground(Color.gray);
        Admin_showPassword.setIcon(new javax.swing.ImageIcon(getClass().getResource(SetLooksAndFeels.passwordNoShowIcon)));
    }
    
    /**
     * Handles the visitor time-in process, writing data to MongoDB.
     */
    private void timeIn(java.awt.event.MouseEvent evt) {                        
        // Kunin yung mga values sa text fields.
        firstName = TimeIn_FnameField.getText().trim();
        middleName = TimeIn_MnameField.getText().trim();
        lastName = TimeIn_LnameField.getText().trim();
        purpose = TimeIn_purposeField.getText().trim();
        office = TimeIn_officeField.getText().trim();
        address = TimeIn_addressField.getText().trim();
        
        // Error checking kung may kulang sa text fields or bawal na special characters. Lalabas lang ng dialog para ma inform si user.
        if ("First Name".equals(firstName) || "Middle Name".equals(middleName) || "Last Name".equals(lastName) || "Address".equals(address)||"Purpose of visit".equals(purpose) || "Office".equals(office))
            dialog = new DialogInform(this,true,"• An important field is empty<br>", "#FFD1D1", "== ERROR ==");
        else if (firstName.matches(".*[^a-zA-Z ].*") || middleName.matches(".*[^a-zA-Z ].*") || lastName.matches(".*[^a-zA-Z ].*") || !address.matches("^[a-zA-Z0-9\\. \\-]+$") || purpose.matches(".*[^a-zA-Z ].*") || !office.matches("^[a-zA-Z0-9\\. \\-]+$"))
            dialog = new DialogInform(this,true,"• Only use letters. No dots, commas, dash, or any other special characters. (Address and Office field can have dots, dashes, and numbers)<br>", "#FFD1D1", "== ERROR ==");
        // If walang error
        else {
            // I lower case yung mga names para compatible safe sa log checking.
            firstName = firstName.toLowerCase();
            middleName = middleName.toLowerCase();
            lastName = lastName.toLowerCase();
            
            MongoCollection<Document> logs = MongoConnection.getInstance().getLogsCollection();
            SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM dd");
            String currentDate = dateFormat.format(new Date());

            // Check if user is already timed in today and hasn't timed out.
            Bson filter = Filters.and(
                Filters.eq("Fname", firstName),
                Filters.eq("Mname", middleName),
                Filters.eq("Lname", lastName),
                Filters.eq("Date", currentDate),
                Filters.eq("TimeOut", "N/A")
            );

            if (logs.countDocuments(filter) > 0) {
                dialog = new DialogInform(this,true, "• Already Timed-in. time out first before checking in again.<br>", "#FFD1D1", "== ERROR ==");
            } else {
                SimpleDateFormat timeFormat = new SimpleDateFormat("hh:mm a");
                String currentTime = timeFormat.format(new Date());
                
                Document newLog = new Document("Fname", firstName)
                        .append("Mname", middleName)
                        .append("Lname", lastName)
                        .append("Address", address)
                        .append("Purpose", purpose)
                        .append("Office", office)
                        .append("Date", currentDate)
                        .append("TimeIn", currentTime)
                        .append("TimeOut", "N/A"); // Placeholder for time-out
                
                logs.insertOne(newLog);
                
                dialog = new DialogInform(this,true, "You have successfully timed-in", "#C1E0FF", "== CHECKED-IN ==");
                setBackPage();
            }
        }
    }                       

    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        Panels = new javax.swing.JTabbedPane();
        Panel_Main = new javax.swing.JPanel();
        Main_bannerIcon = new javax.swing.JLabel();
        Main_bannerTitle = new javax.swing.JTextArea();
        Main_bannerBG = new javax.swing.JLabel();
        Main_timeInClick = new javax.swing.JLabel();
        Main_timeInIcon = new javax.swing.JLabel();
        Main_timeInTxt = new javax.swing.JTextArea();
        Main_timeInButton = new javax.swing.JLabel();
        Main_timeInHighlight = new javax.swing.JLabel();
        Main_timeOutClick = new javax.swing.JLabel();
        Main_timeOutTxt = new javax.swing.JTextArea();
        Main_timeOutIcon = new javax.swing.JLabel();
        Main_timeOutButton = new javax.swing.JLabel();
        Main_timeOutHighlight = new javax.swing.JLabel();
        Main_adminClick = new javax.swing.JLabel();
        Main_adminTxt = new javax.swing.JTextArea();
        Main_adminIcon = new javax.swing.JLabel();
        Main_adminButton = new javax.swing.JLabel();
        Main_adminHighlight = new javax.swing.JLabel();
        Panel_TimeIn = new javax.swing.JPanel();
        TimeIn_backButtonClick = new javax.swing.JLabel();
        TimeIn_backButton = new javax.swing.JLabel();
        TimeIn_backButtonHighlight = new javax.swing.JLabel();
        TimeIn_bannerTitle = new javax.swing.JTextPane();
        TimeIn_bannerIcon = new javax.swing.JLabel();
        TimeIn_bannerBG = new javax.swing.JLabel();
        TimeIn_signButton = new javax.swing.JButton();
        TimeIn_textFields = new javax.swing.JPanel();
        TimeIn_purposeField = new javax.swing.JTextField();
        TimeIn_FnameField = new javax.swing.JTextField();
        TimeIn_MnameField = new javax.swing.JTextField();
        TimeIn_LnameField = new javax.swing.JTextField();
        TimeIn_officeField = new javax.swing.JTextField();
        TimeIn_addressField = new javax.swing.JTextField();
        Panel_TimeOut = new javax.swing.JPanel();
        TimeOut_backButtonClick = new javax.swing.JLabel();
        TimeOut_backButton = new javax.swing.JLabel();
        TimeOut_backButtonHighlight = new javax.swing.JLabel();
        TimeOut_bannerTitle = new javax.swing.JTextPane();
        TimeOut_bannerIcon = new javax.swing.JLabel();
        TimeOut_bannerBG = new javax.swing.JLabel();
        TimeOut_signButton = new javax.swing.JButton();
        TimeOut_textFields = new javax.swing.JPanel();
        TimeOut_FnameField = new javax.swing.JTextField();
        TimeOut_MnameField = new javax.swing.JTextField();
        TimeOut_LnameField = new javax.swing.JTextField();
        Panel_Admin = new javax.swing.JPanel();
        Admin_backButtonClick = new javax.swing.JLabel();
        Admin_backButton = new javax.swing.JLabel();
        Admin_backButtonHighlight = new javax.swing.JLabel();
        Admin_bannerTitle = new javax.swing.JTextPane();
        Admin_bannerIcon = new javax.swing.JLabel();
        Admin_bannerBG = new javax.swing.JLabel();
        Admin_signButton = new javax.swing.JButton();
        Admin_textFields = new javax.swing.JPanel();
        Admin_showPassword = new javax.swing.JLabel();
        Admin_passwordField = new javax.swing.JPasswordField();
        Admin_IDField = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Panel_Main.setBackground(new java.awt.Color(255, 255, 255));
        Panel_Main.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Main_bannerIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.logo)));
        Main_bannerIcon.setText("LOGO");
        Panel_Main.add(Main_bannerIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 100, 100));

        Main_bannerTitle.setEditable(false);
        Main_bannerTitle.setBackground(new java.awt.Color(255, 255, 255));
        Main_bannerTitle.setColumns(20);
        Main_bannerTitle.setFont(new java.awt.Font("Roboto", 1, 40)); // NOI18N
        Main_bannerTitle.setForeground(new java.awt.Color(255, 255, 255));
        Main_bannerTitle.setRows(5);
        Main_bannerTitle.setText("Visitor Form");
        Main_bannerTitle.setOpaque(false);
        Panel_Main.add(Main_bannerTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 50, 890, 50));

        Main_bannerBG.setBackground(gui.SetLooksAndFeels.themeColor);
        Main_bannerBG.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.startpageBanner)));
        Main_bannerBG.setOpaque(true);
        Panel_Main.add(Main_bannerBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1080, 170));

        Main_timeInClick.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.startpageButton)));
        Main_timeInClick.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Main_timeInClick.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Main_timeInClickMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                Main_timeInClickMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                Main_timeInClickMouseReleased(evt);
            }
        });
        Panel_Main.add(Main_timeInClick, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 240, 390, 130));

        Main_timeInIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.signInIcon)));
        Main_timeInIcon.setText("ICON");
        Panel_Main.add(Main_timeInIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 270, 70, 70));

        Main_timeInTxt.setEditable(false);
        Main_timeInTxt.setBackground(new java.awt.Color(255, 255, 255));
        Main_timeInTxt.setColumns(20);
        Main_timeInTxt.setFont(new java.awt.Font("Roboto", 1, 30)); // NOI18N
        Main_timeInTxt.setForeground(new java.awt.Color(255, 255, 255));
        Main_timeInTxt.setRows(5);
        Main_timeInTxt.setText("Time In");
        Main_timeInTxt.setOpaque(false);
        Panel_Main.add(Main_timeInTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(145, 285, 270, 40));

        Main_timeInButton.setBackground(gui.SetLooksAndFeels.themeColor);
        Main_timeInButton.setOpaque(true);
        Main_timeInButton.setRequestFocusEnabled(false);
        Panel_Main.add(Main_timeInButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 240, 390, 130));

        Main_timeInHighlight.setBackground(gui.SetLooksAndFeels.highlight);
        Main_timeInHighlight.setOpaque(true);
        Panel_Main.add(Main_timeInHighlight, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 240, 390, 130));

        Main_timeOutClick.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.startpageButton)));
        Main_timeOutClick.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Main_timeOutClick.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Main_timeOutClickMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                Main_timeOutClickMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                Main_timeOutClickMouseReleased(evt);
            }
        });
        Panel_Main.add(Main_timeOutClick, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 240, 390, 130));

        Main_timeOutTxt.setEditable(false);
        Main_timeOutTxt.setBackground(new java.awt.Color(255, 255, 255));
        Main_timeOutTxt.setColumns(20);
        Main_timeOutTxt.setFont(new java.awt.Font("Roboto", 1, 30)); // NOI18N
        Main_timeOutTxt.setForeground(new java.awt.Color(255, 255, 255));
        Main_timeOutTxt.setRows(5);
        Main_timeOutTxt.setText("Time Out");
        Main_timeOutTxt.setOpaque(false);
        Panel_Main.add(Main_timeOutTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(615, 285, 340, 40));

        Main_timeOutIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.signOutIcon)));
        Main_timeOutIcon.setText("ICON");
        Panel_Main.add(Main_timeOutIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 270, 70, 70));

        Main_timeOutButton.setBackground(gui.SetLooksAndFeels.themeColor);
        Main_timeOutButton.setOpaque(true);
        Panel_Main.add(Main_timeOutButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 240, 390, 130));

        Main_timeOutHighlight.setBackground(gui.SetLooksAndFeels.highlight);
        Main_timeOutHighlight.setOpaque(true);
        Panel_Main.add(Main_timeOutHighlight, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 240, 390, 130));

        Main_adminClick.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.startpageButton)));
        Main_adminClick.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Main_adminClick.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Main_adminClickMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                Main_adminClickMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                Main_adminClickMouseReleased(evt);
            }
        });
        Panel_Main.add(Main_adminClick, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 440, 390, 130));

        Main_adminTxt.setEditable(false);
        Main_adminTxt.setBackground(new java.awt.Color(255, 255, 255));
        Main_adminTxt.setColumns(20);
        Main_adminTxt.setFont(new java.awt.Font("Roboto", 1, 30)); // NOI18N
        Main_adminTxt.setForeground(new java.awt.Color(255, 255, 255));
        Main_adminTxt.setRows(5);
        Main_adminTxt.setText("Logs");
        Main_adminTxt.setOpaque(false);
        Panel_Main.add(Main_adminTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 486, 300, 40));

        Main_adminIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.adminIcon)));
        Main_adminIcon.setText("ICON");
        Panel_Main.add(Main_adminIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 470, 70, 70));

        Main_adminButton.setBackground(gui.SetLooksAndFeels.themeColor);
        Main_adminButton.setOpaque(true);
        Panel_Main.add(Main_adminButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 440, 390, 130));

        Main_adminHighlight.setBackground(gui.SetLooksAndFeels.highlight);
        Main_adminHighlight.setOpaque(true);
        Panel_Main.add(Main_adminHighlight, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 440, 390, 130));

        Panels.addTab("tab1", Panel_Main);

        Panel_TimeIn.setBackground(new java.awt.Color(255, 255, 255));
        Panel_TimeIn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                Panel_TimeInMouseReleased(evt);
            }
        });
        Panel_TimeIn.setLayout(null);

        TimeIn_backButtonClick.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.backButtonIcon)));
        TimeIn_backButtonClick.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        TimeIn_backButtonClick.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                TimeIn_backButtonClickMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                TimeIn_backButtonClickMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                TimeIn_backButtonClickMouseReleased(evt);
            }
        });
        Panel_TimeIn.add(TimeIn_backButtonClick);
        TimeIn_backButtonClick.setBounds(30, 30, 60, 60);

        TimeIn_backButton.setBackground(gui.SetLooksAndFeels.themeColor);
        TimeIn_backButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        TimeIn_backButton.setOpaque(true);
        Panel_TimeIn.add(TimeIn_backButton);
        TimeIn_backButton.setBounds(30, 30, 60, 60);

        TimeIn_backButtonHighlight.setBackground(gui.SetLooksAndFeels.highlight);
        TimeIn_backButtonHighlight.setOpaque(true);
        Panel_TimeIn.add(TimeIn_backButtonHighlight);
        TimeIn_backButtonHighlight.setBounds(30, 30, 60, 60);

        TimeIn_bannerTitle.setEditable(false);
        TimeIn_bannerTitle.setBackground(new java.awt.Color(255, 255, 255));
        TimeIn_bannerTitle.setContentType("text/html"); // NOI18N
        TimeIn_bannerTitle.setFont(new java.awt.Font("Roboto", 1, 40)); // NOI18N
        TimeIn_bannerTitle.setForeground(new java.awt.Color(255, 255, 255));
        TimeIn_bannerTitle.setText("<html>\r <center> TIME IN");
        TimeIn_bannerTitle.setOpaque(false);
        Panel_TimeIn.add(TimeIn_bannerTitle);
        TimeIn_bannerTitle.setBounds(400, 160, 290, 50);

        TimeIn_bannerIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Time-In Icon [L].png"))); // NOI18N
        TimeIn_bannerIcon.setText("ICON");
        Panel_TimeIn.add(TimeIn_bannerIcon);
        TimeIn_bannerIcon.setBounds(490, 40, 110, 110);

        TimeIn_bannerBG.setBackground(gui.SetLooksAndFeels.themeColor);
        TimeIn_bannerBG.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.signBanner)));
        TimeIn_bannerBG.setOpaque(true);
        Panel_TimeIn.add(TimeIn_bannerBG);
        TimeIn_bannerBG.setBounds(300, 0, 500, 250);

        TimeIn_signButton.setBackground(gui.SetLooksAndFeels.themeColor);
        TimeIn_signButton.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        TimeIn_signButton.setForeground(new java.awt.Color(255, 255, 255));
        TimeIn_signButton.setText("TIME IN");
        TimeIn_signButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        TimeIn_signButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                timeIn(evt);
            }
        });
        Panel_TimeIn.add(TimeIn_signButton);
        TimeIn_signButton.setBounds(370, 550, 340, 60);

        TimeIn_textFields.setBackground(new java.awt.Color(255, 255, 255));
        TimeIn_textFields.setOpaque(false);
        TimeIn_textFields.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TimeIn_purposeField.setBackground(new java.awt.Color(255, 255, 255));
        TimeIn_purposeField.setFont(new java.awt.Font("Roboto", 0, 18)); // NOI18N
        TimeIn_purposeField.setForeground(java.awt.Color.gray);
        TimeIn_purposeField.setText("Purpose of visit");
        TimeIn_purposeField.setCaretColor(new java.awt.Color(51, 51, 51));
        TimeIn_purposeField.setMargin(new java.awt.Insets(2, 20, 2, 20));
        TimeIn_purposeField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                TimeIn_purposeFieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                TimeIn_purposeFieldFocusLost(evt);
            }
        });
        TimeIn_textFields.add(TimeIn_purposeField, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 190, 370, 50));

        TimeIn_FnameField.setBackground(new java.awt.Color(255, 255, 255));
        TimeIn_FnameField.setFont(new java.awt.Font("Roboto", 0, 18)); // NOI18N
        TimeIn_FnameField.setForeground(java.awt.Color.gray);
        TimeIn_FnameField.setText("First Name");
        TimeIn_FnameField.setCaretColor(new java.awt.Color(51, 51, 51));
        TimeIn_FnameField.setMargin(new java.awt.Insets(2, 20, 2, 20));
        TimeIn_FnameField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                TimeIn_FnameFieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                TimeIn_FnameFieldFocusLost(evt);
            }
        });
        TimeIn_textFields.add(TimeIn_FnameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 30, 200, 50));

        TimeIn_MnameField.setBackground(new java.awt.Color(255, 255, 255));
        TimeIn_MnameField.setFont(new java.awt.Font("Roboto", 0, 18)); // NOI18N
        TimeIn_MnameField.setForeground(java.awt.Color.gray);
        TimeIn_MnameField.setText("Middle Name");
        TimeIn_MnameField.setCaretColor(new java.awt.Color(51, 51, 51));
        TimeIn_MnameField.setMargin(new java.awt.Insets(2, 20, 2, 20));
        TimeIn_MnameField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                TimeIn_MnameFieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                TimeIn_MnameFieldFocusLost(evt);
            }
        });
        TimeIn_textFields.add(TimeIn_MnameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 30, 200, 50));

        TimeIn_LnameField.setBackground(new java.awt.Color(255, 255, 255));
        TimeIn_LnameField.setFont(new java.awt.Font("Roboto", 0, 18)); // NOI18N
        TimeIn_LnameField.setForeground(java.awt.Color.gray);
        TimeIn_LnameField.setText("Last Name");
        TimeIn_LnameField.setCaretColor(new java.awt.Color(51, 51, 51));
        TimeIn_LnameField.setMargin(new java.awt.Insets(2, 20, 2, 20));
        TimeIn_LnameField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                TimeIn_LnameFieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                TimeIn_LnameFieldFocusLost(evt);
            }
        });
        TimeIn_textFields.add(TimeIn_LnameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 30, 200, 50));

        TimeIn_officeField.setBackground(new java.awt.Color(255, 255, 255));
        TimeIn_officeField.setFont(new java.awt.Font("Roboto", 0, 18)); // NOI18N
        TimeIn_officeField.setForeground(java.awt.Color.gray);
        TimeIn_officeField.setText("Office");
        TimeIn_officeField.setCaretColor(new java.awt.Color(51, 51, 51));
        TimeIn_officeField.setMargin(new java.awt.Insets(2, 20, 2, 20));
        TimeIn_officeField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                TimeIn_officeFieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                TimeIn_officeFieldFocusLost(evt);
            }
        });
        TimeIn_textFields.add(TimeIn_officeField, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 190, 240, 50));

        TimeIn_addressField.setBackground(new java.awt.Color(255, 255, 255));
        TimeIn_addressField.setFont(new java.awt.Font("Roboto", 0, 18)); // NOI18N
        TimeIn_addressField.setForeground(java.awt.Color.gray);
        TimeIn_addressField.setText("Address");
        TimeIn_addressField.setCaretColor(new java.awt.Color(51, 51, 51));
        TimeIn_addressField.setMargin(new java.awt.Insets(2, 20, 2, 20));
        TimeIn_addressField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                TimeIn_addressFieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                TimeIn_addressFieldFocusLost(evt);
            }
        });
        TimeIn_textFields.add(TimeIn_addressField, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 110, 620, 50));

        Panel_TimeIn.add(TimeIn_textFields);
        TimeIn_textFields.setBounds(180, 270, 740, 260);

        Panels.addTab("tab2", Panel_TimeIn);

        Panel_TimeOut.setBackground(new java.awt.Color(255, 255, 255));
        Panel_TimeOut.setLayout(null);

        TimeOut_backButtonClick.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.backButtonIcon)));
        TimeOut_backButtonClick.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        TimeOut_backButtonClick.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                TimeOut_backButtonClickMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                TimeOut_backButtonClickMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                TimeOut_backButtonClickMouseReleased(evt);
            }
        });
        Panel_TimeOut.add(TimeOut_backButtonClick);
        TimeOut_backButtonClick.setBounds(30, 30, 60, 60);

        TimeOut_backButton.setBackground(gui.SetLooksAndFeels.themeColor);
        TimeOut_backButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        TimeOut_backButton.setOpaque(true);
        Panel_TimeOut.add(TimeOut_backButton);
        TimeOut_backButton.setBounds(30, 30, 60, 60);

        TimeOut_backButtonHighlight.setBackground(gui.SetLooksAndFeels.highlight);
        TimeOut_backButtonHighlight.setOpaque(true);
        Panel_TimeOut.add(TimeOut_backButtonHighlight);
        TimeOut_backButtonHighlight.setBounds(30, 30, 60, 60);

        TimeOut_bannerTitle.setEditable(false);
        TimeOut_bannerTitle.setBackground(new java.awt.Color(255, 255, 255));
        TimeOut_bannerTitle.setContentType("text/html"); // NOI18N
        TimeOut_bannerTitle.setFont(new java.awt.Font("Roboto", 1, 40)); // NOI18N
        TimeOut_bannerTitle.setForeground(new java.awt.Color(255, 255, 255));
        TimeOut_bannerTitle.setText("<html>\r <center> TIME OUT");
        TimeOut_bannerTitle.setToolTipText("");
        TimeOut_bannerTitle.setOpaque(false);
        Panel_TimeOut.add(TimeOut_bannerTitle);
        TimeOut_bannerTitle.setBounds(400, 160, 290, 50);

        TimeOut_bannerIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Time-Out Icon [L].png"))); // NOI18N
        TimeOut_bannerIcon.setText("ICON");
        Panel_TimeOut.add(TimeOut_bannerIcon);
        TimeOut_bannerIcon.setBounds(490, 40, 110, 110);

        TimeOut_bannerBG.setBackground(gui.SetLooksAndFeels.themeColor);
        TimeOut_bannerBG.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.signBanner)));
        TimeOut_bannerBG.setOpaque(true);
        Panel_TimeOut.add(TimeOut_bannerBG);
        TimeOut_bannerBG.setBounds(300, 0, 500, 250);

        TimeOut_signButton.setBackground(gui.SetLooksAndFeels.themeColor);
        TimeOut_signButton.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        TimeOut_signButton.setForeground(new java.awt.Color(255, 255, 255));
        TimeOut_signButton.setText("TIME OUT");
        TimeOut_signButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        TimeOut_signButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                timeOut(evt);
            }
        });
        Panel_TimeOut.add(TimeOut_signButton);
        TimeOut_signButton.setBounds(370, 550, 340, 60);

        TimeOut_textFields.setBackground(new java.awt.Color(255, 255, 255));
        TimeOut_textFields.setOpaque(false);
        TimeOut_textFields.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TimeOut_FnameField.setBackground(new java.awt.Color(255, 255, 255));
        TimeOut_FnameField.setFont(new java.awt.Font("Roboto", 0, 18)); // NOI18N
        TimeOut_FnameField.setForeground(java.awt.Color.gray);
        TimeOut_FnameField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TimeOut_FnameField.setText("First Name");
        TimeOut_FnameField.setCaretColor(new java.awt.Color(51, 51, 51));
        TimeOut_FnameField.setMargin(new java.awt.Insets(2, 20, 2, 20));
        TimeOut_FnameField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                TimeOut_FnameFieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                TimeOut_FnameFieldFocusLost(evt);
            }
        });
        TimeOut_textFields.add(TimeOut_FnameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 240, 50));

        TimeOut_MnameField.setBackground(new java.awt.Color(255, 255, 255));
        TimeOut_MnameField.setFont(new java.awt.Font("Roboto", 0, 18)); // NOI18N
        TimeOut_MnameField.setForeground(java.awt.Color.gray);
        TimeOut_MnameField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TimeOut_MnameField.setText("Middle Name");
        TimeOut_MnameField.setCaretColor(new java.awt.Color(51, 51, 51));
        TimeOut_MnameField.setMargin(new java.awt.Insets(2, 20, 2, 20));
        TimeOut_MnameField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                TimeOut_MnameFieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                TimeOut_MnameFieldFocusLost(evt);
            }
        });
        TimeOut_textFields.add(TimeOut_MnameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 240, 50));

        TimeOut_LnameField.setBackground(new java.awt.Color(255, 255, 255));
        TimeOut_LnameField.setFont(new java.awt.Font("Roboto", 0, 18)); // NOI18N
        TimeOut_LnameField.setForeground(java.awt.Color.gray);
        TimeOut_LnameField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TimeOut_LnameField.setText("Last Name");
        TimeOut_LnameField.setCaretColor(new java.awt.Color(51, 51, 51));
        TimeOut_LnameField.setMargin(new java.awt.Insets(2, 20, 2, 20));
        TimeOut_LnameField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                TimeOut_LnameFieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                TimeOut_LnameFieldFocusLost(evt);
            }
        });
        TimeOut_textFields.add(TimeOut_LnameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 240, 50));

        Panel_TimeOut.add(TimeOut_textFields);
        TimeOut_textFields.setBounds(420, 280, 240, 250);

        Panels.addTab("tab2", Panel_TimeOut);

        Panel_Admin.setBackground(new java.awt.Color(255, 255, 255));
        Panel_Admin.setLayout(null);

        Admin_backButtonClick.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.backButtonIcon)));
        Admin_backButtonClick.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Admin_backButtonClick.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Admin_backButtonClickMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                Admin_backButtonClickMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                Admin_backButtonClickMouseReleased(evt);
            }
        });
        Panel_Admin.add(Admin_backButtonClick);
        Admin_backButtonClick.setBounds(30, 30, 60, 60);

        Admin_backButton.setBackground(gui.SetLooksAndFeels.themeColor);
        Admin_backButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Admin_backButton.setOpaque(true);
        Panel_Admin.add(Admin_backButton);
        Admin_backButton.setBounds(30, 30, 60, 60);

        Admin_backButtonHighlight.setBackground(gui.SetLooksAndFeels.highlight);
        Admin_backButtonHighlight.setOpaque(true);
        Panel_Admin.add(Admin_backButtonHighlight);
        Admin_backButtonHighlight.setBounds(30, 30, 60, 60);

        Admin_bannerTitle.setEditable(false);
        Admin_bannerTitle.setBackground(new java.awt.Color(255, 255, 255));
        Admin_bannerTitle.setContentType("text/html"); // NOI18N
        Admin_bannerTitle.setFont(new java.awt.Font("Roboto", 1, 40)); // NOI18N
        Admin_bannerTitle.setForeground(new java.awt.Color(255, 255, 255));
        Admin_bannerTitle.setText("<html>\r\n<center>\nADMIN\n");
        Admin_bannerTitle.setOpaque(false);
        Panel_Admin.add(Admin_bannerTitle);
        Admin_bannerTitle.setBounds(400, 160, 290, 50);

        Admin_bannerIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Admin Icon [L].png"))); // NOI18N
        Admin_bannerIcon.setText("ICON");
        Panel_Admin.add(Admin_bannerIcon);
        Admin_bannerIcon.setBounds(490, 40, 110, 110);

        Admin_bannerBG.setBackground(gui.SetLooksAndFeels.themeColor);
        Admin_bannerBG.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.signBanner)));
        Admin_bannerBG.setOpaque(true);
        Panel_Admin.add(Admin_bannerBG);
        Admin_bannerBG.setBounds(300, 0, 500, 250);

        Admin_signButton.setBackground(gui.SetLooksAndFeels.themeColor);
        Admin_signButton.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        Admin_signButton.setForeground(new java.awt.Color(255, 255, 255));
        Admin_signButton.setText("SIGN IN");
        Admin_signButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Admin_signButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                adminSignIn(evt);
            }
        });
        Panel_Admin.add(Admin_signButton);
        Admin_signButton.setBounds(370, 550, 340, 60);

        Admin_textFields.setBackground(new java.awt.Color(255, 255, 255));
        Admin_textFields.setOpaque(false);
        Admin_textFields.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Admin_showPassword.setIcon(new javax.swing.ImageIcon(getClass().getResource(gui.SetLooksAndFeels.passwordNoShowIcon)));
        Admin_showPassword.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Admin_showPassword.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                Admin_showPasswordMouseReleased(evt);
            }
        });
        Admin_textFields.add(Admin_showPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 180, 30, 30));

        Admin_passwordField.setBackground(new java.awt.Color(255, 255, 255));
        Admin_passwordField.setFont(new java.awt.Font("Roboto", 0, 18)); // NOI18N
        Admin_passwordField.setForeground(java.awt.Color.gray);
        Admin_passwordField.setText("Password");
        Admin_passwordField.setCaretColor(new java.awt.Color(51, 51, 51));
        Admin_passwordField.setEchoChar('\u0000');
        Admin_passwordField.setMargin(new java.awt.Insets(2, 20, 2, 60));
        Admin_passwordField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                Admin_passwordFieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                Admin_passwordFieldFocusLost(evt);
            }
        });
        Admin_textFields.add(Admin_passwordField, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 500, 50));

        Admin_IDField.setBackground(new java.awt.Color(255, 255, 255));
        Admin_IDField.setFont(new java.awt.Font("Roboto", 0, 18)); // NOI18N
        Admin_IDField.setForeground(java.awt.Color.gray);
        Admin_IDField.setText("ID");
        Admin_IDField.setCaretColor(new java.awt.Color(51, 51, 51));
        Admin_IDField.setMargin(new java.awt.Insets(2, 20, 2, 20));
        Admin_IDField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                Admin_IDFieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                Admin_IDFieldFocusLost(evt);
            }
        });
        Admin_textFields.add(Admin_IDField, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 90, 500, 50));

        Panel_Admin.add(Admin_textFields);
        Admin_textFields.setBounds(290, 250, 500, 340);

        Panels.addTab("tab2", Panel_Admin);

        getContentPane().add(Panels, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -33, 1080, 690));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>                        

    private void Main_timeInClickMouseReleased(java.awt.event.MouseEvent evt) {                                               
        Panels.setSelectedIndex(1);
    }                                              

    private void Main_timeOutClickMouseReleased(java.awt.event.MouseEvent evt) {                                                
        Panels.setSelectedIndex(2);
    }                                               

    private void Main_adminClickMouseReleased(java.awt.event.MouseEvent evt) {                                              
        Panels.setSelectedIndex(3);
    }                                             

    private void Panel_TimeInMouseReleased(java.awt.event.MouseEvent evt) {                                           
        Panel_TimeIn.requestFocusInWindow();
    }                                          

    private void TimeIn_FnameFieldFocusGained(java.awt.event.FocusEvent evt) {                                              
        setDefaultText(TimeIn_FnameField.getText(),TimeIn_FnameField, "First Name");
    }                                             

    private void TimeIn_FnameFieldFocusLost(java.awt.event.FocusEvent evt) {                                            
        setDefaultTextOnFocusLost(TimeIn_FnameField.getText(),TimeIn_FnameField, "First Name");
    }                                           

    private void TimeIn_purposeFieldFocusLost(java.awt.event.FocusEvent evt) {                                              
        setDefaultTextOnFocusLost(TimeIn_purposeField.getText(),TimeIn_purposeField, "Purpose of visit");
    }                                             

    private void TimeIn_purposeFieldFocusGained(java.awt.event.FocusEvent evt) {                                                
        setDefaultText(TimeIn_purposeField.getText(),TimeIn_purposeField, "Purpose of visit");
    }                                               

    private void TimeIn_officeFieldFocusGained(java.awt.event.FocusEvent evt) {                                               
        setDefaultText(TimeIn_officeField.getText(),TimeIn_officeField, "Office");
    }                                              

    private void TimeIn_officeFieldFocusLost(java.awt.event.FocusEvent evt) {                                             
        setDefaultTextOnFocusLost(TimeIn_officeField.getText(),TimeIn_officeField, "Office");
    }                                            

    private void Main_timeInClickMouseEntered(java.awt.event.MouseEvent evt) {                                              
        highlightButton(Main_timeInButton, false);
    }                                             

    private void Main_timeInClickMouseExited(java.awt.event.MouseEvent evt) {                                             
        highlightButton(Main_timeInButton, true);
    }                                            

    private void Main_timeOutClickMouseEntered(java.awt.event.MouseEvent evt) {                                               
        highlightButton(Main_timeOutButton, false);
    }                                              

    private void Main_timeOutClickMouseExited(java.awt.event.MouseEvent evt) {                                              
        highlightButton(Main_timeOutButton, true);
    }                                             

    private void Main_adminClickMouseEntered(java.awt.event.MouseEvent evt) {                                             
        highlightButton(Main_adminButton, false);
    }                                            

    private void Main_adminClickMouseExited(java.awt.event.MouseEvent evt) {                                            
        highlightButton(Main_adminButton, true);
    }                                           

    private void TimeIn_backButtonClickMouseReleased(java.awt.event.MouseEvent evt) {                                                     
        setBackPage();
    }                                                    

    private void TimeIn_backButtonClickMouseEntered(java.awt.event.MouseEvent evt) {                                                    
        highlightButton(TimeIn_backButton, false);
    }                                                   

    private void TimeIn_backButtonClickMouseExited(java.awt.event.MouseEvent evt) {                                                   
        highlightButton(TimeIn_backButton, true);
    }                                                  

    private void Admin_backButtonClickMouseEntered(java.awt.event.MouseEvent evt) {                                                   
        highlightButton(Admin_backButton, false);
    }                                                  

    private void Admin_backButtonClickMouseExited(java.awt.event.MouseEvent evt) {                                                  
        highlightButton(Admin_backButton, true);
    }                                                 

    private void Admin_backButtonClickMouseReleased(java.awt.event.MouseEvent evt) {                                                    
        setBackPage();
    }                                                   

    /**
     * Handles admin sign-in by checking credentials against the MongoDB 'admins' collection.
     */
    private void adminSignIn(java.awt.event.MouseEvent evt) {                             
        // Get lang yung values sa text box
        ID = Admin_IDField.getText().trim();
        password = String.valueOf(Admin_passwordField.getPassword());
        
        // Error checking kung may kulang sa text fields or bawal na special characters. Lalabas lang ng dialog para ma inform si admin.
        if ("ID".equals(ID) || "Password".equals(password))
            dialog = new DialogInform(this,true,"• An important field is empty<br>", "#FFD1D1", "== ERROR ==");
        else if (!ID.matches("^\\d+$"))
            dialog = new DialogInform(this,true,"• ID must only consist of numbers.<br>", "#FFD1D1", "== ERROR ==");
        // Walang error
        else {
            MongoCollection<Document> admins = MongoConnection.getInstance().getAdminCollection();
            
            Bson filter = Filters.and(
                Filters.eq("ID", ID),
                Filters.eq("Pass", password)
            );

            if (admins.countDocuments(filter) > 0) {
                dispose();
                new FrameAdminpage(); 
            } else {
                dialog = new DialogInform(this,true,"Invalid. Either wrong ID or Password", "#FFD1D1", "== ERROR ==");
            }
        }
    }                            

    private void Admin_showPasswordMouseReleased(java.awt.event.MouseEvent evt) {                                                 
        if (Admin_passwordField.getEchoChar() == '*') {
            Admin_showPassword.setIcon(new javax.swing.ImageIcon(getClass().getResource(SetLooksAndFeels.passwordShowIcon)));
            Admin_passwordField.setEchoChar((char) 0);
        } else {
            Admin_showPassword.setIcon(new javax.swing.ImageIcon(getClass().getResource(SetLooksAndFeels.passwordNoShowIcon)));
            Admin_passwordField.setEchoChar('*');
        }
    }                                                

    private void Admin_passwordFieldFocusGained(java.awt.event.FocusEvent evt) {                                                
        setDefaultPass(String.valueOf(Admin_passwordField.getPassword()),Admin_passwordField, "Password");
    }                                               

    private void Admin_passwordFieldFocusLost(java.awt.event.FocusEvent evt) {                                              
        setDefaultPassOnFocusLost(String.valueOf(Admin_passwordField.getPassword()),Admin_passwordField, "Password",Admin_showPassword);
    }                                             

    private void Admin_IDFieldFocusGained(java.awt.event.FocusEvent evt) {                                          
        setDefaultText(Admin_IDField.getText(),Admin_IDField, "ID");
    }                                         

    private void Admin_IDFieldFocusLost(java.awt.event.FocusEvent evt) {                                        
        setDefaultTextOnFocusLost(Admin_IDField.getText(),Admin_IDField, "ID");
    }                                       

    private void TimeIn_MnameFieldFocusGained(java.awt.event.FocusEvent evt) {                                              
        setDefaultText(TimeIn_MnameField.getText(),TimeIn_MnameField, "Middle Name");
    }                                             

    private void TimeIn_MnameFieldFocusLost(java.awt.event.FocusEvent evt) {                                            
        setDefaultTextOnFocusLost(TimeIn_MnameField.getText(),TimeIn_MnameField, "Middle Name");
    }                                           

    private void TimeIn_LnameFieldFocusGained(java.awt.event.FocusEvent evt) {                                              
        setDefaultText(TimeIn_LnameField.getText(),TimeIn_LnameField, "Last Name");
    }                                             

    private void TimeIn_LnameFieldFocusLost(java.awt.event.FocusEvent evt) {                                            
        setDefaultTextOnFocusLost(TimeIn_LnameField.getText(),TimeIn_LnameField, "Last Name");
    }                                           

    private void TimeOut_backButtonClickMouseEntered(java.awt.event.MouseEvent evt) {                                                     
        highlightButton(TimeOut_backButton, false);
    }                                                    

    private void TimeOut_backButtonClickMouseExited(java.awt.event.MouseEvent evt) {                                                    
        highlightButton(TimeOut_backButton, true);
    }                                                   

    private void TimeOut_backButtonClickMouseReleased(java.awt.event.MouseEvent evt) {                                                      
        setBackPage();
    }                                                     

    /**
     * Handles the visitor time-out process, updating the corresponding record in MongoDB.
     */
    private void timeOut(java.awt.event.MouseEvent evt) {                         
        // Get lang yung values sa text field
        firstName = TimeOut_FnameField.getText().trim();
        middleName = TimeOut_MnameField.getText().trim();
        lastName = TimeOut_LnameField.getText().trim();
        
        // Error checking kung may kulang sa text fields or bawal na special characters. Lalabas lang ng dialog para ma inform si user.
        if ("First Name".equals(firstName) || "Middle Name".equals(middleName) || "Last Name".equals(lastName))
            dialog = new DialogInform(this,true,"• An important field is empty<br>", "#FFD1D1", "== ERROR ==");
        else if (firstName.matches(".*[^a-zA-Z ].*") || middleName.matches(".*[^a-zA-Z ].*") || lastName.matches(".*[^a-zA-Z ].*"))
            dialog = new DialogInform(this,true,"• Only use letters. No dots, commas, dash, or any other special characters.<br>", "#FFD1D1", "== ERROR ==");
        // Walang errors
        else {
            // I lower case yung mga names para compatible safe sa log checking.
            firstName = firstName.toLowerCase();
            middleName = middleName.toLowerCase();
            lastName = lastName.toLowerCase();
            
            MongoCollection<Document> logs = MongoConnection.getInstance().getLogsCollection();
            SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM dd");
            String currentDate = dateFormat.format(new Date());
            
            // Find user that is timed in today but not timed out
            Bson filter = Filters.and(
                Filters.eq("Fname", firstName),
                Filters.eq("Mname", middleName),
                Filters.eq("Lname", lastName),
                Filters.eq("Date", currentDate),
                Filters.eq("TimeOut", "N/A")
            );

            SimpleDateFormat timeFormat = new SimpleDateFormat("hh:mm a");
            String currentTime = timeFormat.format(new Date());
            
            Bson update = Updates.set("TimeOut", currentTime);
            
            UpdateResult updateResult = logs.updateOne(filter, update);

            if (updateResult.getModifiedCount() > 0) {
                dialog = new DialogInform(this,true, "You have successfully checked out", "#C1E0FF", "== CHECKED-OUT ==");
                setBackPage();
            } else {
                dialog = new DialogInform(this,true, "• You haven't timed-in yet. time in first.<br>", "#FFD1D1", "== ERROR ==");
            }
        }
    }                        

    private void TimeOut_LnameFieldFocusLost(java.awt.event.FocusEvent evt) {                                             
        setDefaultTextOnFocusLost(TimeOut_LnameField.getText(),TimeOut_LnameField, "Last Name");
    }                                            

    private void TimeOut_LnameFieldFocusGained(java.awt.event.FocusEvent evt) {                                               
        setDefaultText(TimeOut_LnameField.getText(),TimeOut_LnameField, "Last Name");
    }                                              

    private void TimeOut_MnameFieldFocusLost(java.awt.event.FocusEvent evt) {                                             
        setDefaultTextOnFocusLost(TimeOut_MnameField.getText(),TimeOut_MnameField, "Middle Name");
    }                                            

    private void TimeOut_MnameFieldFocusGained(java.awt.event.FocusEvent evt) {                                               
        setDefaultText(TimeOut_MnameField.getText(),TimeOut_MnameField, "Middle Name");
    }                                              

    private void TimeOut_FnameFieldFocusLost(java.awt.event.FocusEvent evt) {                                             
        setDefaultTextOnFocusLost(TimeOut_FnameField.getText(),TimeOut_FnameField, "First Name");
    }                                            

    private void TimeOut_FnameFieldFocusGained(java.awt.event.FocusEvent evt) {                                               
        setDefaultText(TimeOut_FnameField.getText(),TimeOut_FnameField, "First Name");
    }                                              

    private void TimeIn_addressFieldFocusGained(java.awt.event.FocusEvent evt) {                                                
        setDefaultText(TimeIn_addressField.getText(),TimeIn_addressField, "Address");
    }                                               

    private void TimeIn_addressFieldFocusLost(java.awt.event.FocusEvent evt) {                                              
        setDefaultTextOnFocusLost(TimeIn_addressField.getText(),TimeIn_addressField, "Address");
    }                                             
 
    private void setDefaultText(String Username, JTextField textField, String defaultText) {
        if (Username.equals(defaultText) || Username.isBlank()) {
            textField.setText("");
            textField.setForeground(Color.black);
        }
    }
    
    private void setDefaultTextOnFocusLost(String Username, JTextField textField, String defaultText) {
        if (Username.equals("") || Username.isBlank()) {
            textField.setText(defaultText);
            textField.setForeground(Color.gray);
        }
    }
    
    private void setDefaultPass (String Password,JPasswordField passwordField, String defaultText) {
        if (Password.equals(defaultText)) {
                passwordField.setText("");
                passwordField.setEchoChar('*');
                passwordField.setForeground(Color.black);
            }  
    }

    private void setDefaultPassOnFocusLost (String Password,JPasswordField passwordField, String defaultText, JLabel jLabel) {
        if (Password.equals("")) {
                passwordField.setText(defaultText);
                passwordField.setEchoChar((char) 0);
                passwordField.setForeground(Color.gray);
                jLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource(SetLooksAndFeels.passwordNoShowIcon)));
            }  
    }
    
    private void highlightButton(JLabel component, boolean show) {
        component.setVisible(show);
    }

    public static void main(String args[]) {
        LooksAndFeels();
        FrameStartpage frame = new FrameStartpage();
        frame.setVisible(true);
    }

    // Variables declaration - do not modify                     
    private javax.swing.JTextField Admin_IDField;
    private javax.swing.JLabel Admin_backButton;
    private javax.swing.JLabel Admin_backButtonClick;
    private javax.swing.JLabel Admin_backButtonHighlight;
    private javax.swing.JLabel Admin_bannerBG;
    private javax.swing.JLabel Admin_bannerIcon;
    private javax.swing.JTextPane Admin_bannerTitle;
    private javax.swing.JPasswordField Admin_passwordField;
    private javax.swing.JLabel Admin_showPassword;
    private javax.swing.JButton Admin_signButton;
    private javax.swing.JPanel Admin_textFields;
    private javax.swing.JLabel Main_adminButton;
    private javax.swing.JLabel Main_adminClick;
    private javax.swing.JLabel Main_adminHighlight;
    private javax.swing.JLabel Main_adminIcon;
    private javax.swing.JTextArea Main_adminTxt;
    private javax.swing.JLabel Main_bannerBG;
    private javax.swing.JLabel Main_bannerIcon;
    private javax.swing.JTextArea Main_bannerTitle;
    private javax.swing.JLabel Main_timeInButton;
    private javax.swing.JLabel Main_timeInClick;
    private javax.swing.JLabel Main_timeInHighlight;
    private javax.swing.JLabel Main_timeInIcon;
    private javax.swing.JTextArea Main_timeInTxt;
    private javax.swing.JLabel Main_timeOutButton;
    private javax.swing.JLabel Main_timeOutClick;
    private javax.swing.JLabel Main_timeOutHighlight;
    private javax.swing.JLabel Main_timeOutIcon;
    private javax.swing.JTextArea Main_timeOutTxt;
    private javax.swing.JPanel Panel_Admin;
    private javax.swing.JPanel Panel_Main;
    private javax.swing.JPanel Panel_TimeIn;
    private javax.swing.JPanel Panel_TimeOut;
    private javax.swing.JTabbedPane Panels;
    private javax.swing.JTextField TimeIn_FnameField;
    private javax.swing.JTextField TimeIn_LnameField;
    private javax.swing.JTextField TimeIn_MnameField;
    private javax.swing.JTextField TimeIn_addressField;
    private javax.swing.JLabel TimeIn_backButton;
    private javax.swing.JLabel TimeIn_backButtonClick;
    private javax.swing.JLabel TimeIn_backButtonHighlight;
    private javax.swing.JLabel TimeIn_bannerBG;
    private javax.swing.JLabel TimeIn_bannerIcon;
    private javax.swing.JTextPane TimeIn_bannerTitle;
    private javax.swing.JTextField TimeIn_officeField;
    private javax.swing.JTextField TimeIn_purposeField;
    private javax.swing.JButton TimeIn_signButton;
    private javax.swing.JPanel TimeIn_textFields;
    private javax.swing.JTextField TimeOut_FnameField;
    private javax.swing.JTextField TimeOut_LnameField;
    private javax.swing.JTextField TimeOut_MnameField;
    private javax.swing.JLabel TimeOut_backButton;
    private javax.swing.JLabel TimeOut_backButtonClick;
    private javax.swing.JLabel TimeOut_backButtonHighlight;
    private javax.swing.JLabel TimeOut_bannerBG;
    private javax.swing.JLabel TimeOut_bannerIcon;
    private javax.swing.JTextPane TimeOut_bannerTitle;
    private javax.swing.JButton TimeOut_signButton;
    private javax.swing.JPanel TimeOut_textFields;
    // End of variables declaration                   
}