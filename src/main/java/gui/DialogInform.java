package gui;
import java.awt.Color;

// Class para sa dialogs
public class DialogInform extends javax.swing.JDialog {
    public DialogInform(java.awt.Frame parent, boolean modal, String textBody, String bgcolor, String textTitle) {
        super(parent, modal);
        initComponents();
        // Set yung title, bodytexts, and color based sa attributes na pinasa sa pag call nito.
        bodyText.setText("<html>" + textBody);
        title.setText("<html>" + textTitle);
        bodyText.repaint();
        mainPanel.setBackground(Color.decode(bgcolor));
        setVisible(true);
    }
    
    // MISC SWING COMPONENTS METHODS BELOW //
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        title = new javax.swing.JLabel();
        bodyText = new javax.swing.JLabel();
        confirmButton = new javax.swing.JButton();
        bottomBG = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setIconImages(null);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        mainPanel.setBackground(new java.awt.Color(255, 255, 255));
        mainPanel.setLayout(null);

        title.setBackground(new Color(255, 255, 255, 80));
        title.setFont(new java.awt.Font("Roboto Black", 0, 33)); // NOI18N
        title.setForeground(new java.awt.Color(51, 51, 51));
        title.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        title.setText("TITLE");
        mainPanel.add(title);
        title.setBounds(0, 0, 400, 60);

        bodyText.setBackground(new Color(255, 255, 255, 80));
        bodyText.setFont(new java.awt.Font("Roboto", 0, 16)); // NOI18N
        bodyText.setForeground(new java.awt.Color(0, 0, 0));
        bodyText.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        bodyText.setText("BODY TEXT");
        bodyText.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 20, 1, 20));
        bodyText.setOpaque(true);
        mainPanel.add(bodyText);
        bodyText.setBounds(0, 60, 400, 120);

        confirmButton.setBackground(new java.awt.Color(255, 255, 255));
        confirmButton.setForeground(new java.awt.Color(51, 51, 51));
        confirmButton.setText("Confirm");
        confirmButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                closeDialog(evt);
            }
        });
        mainPanel.add(confirmButton);
        confirmButton.setBounds(150, 180, 100, 30);

        bottomBG.setBackground(new Color(255, 255, 255, 80));
        bottomBG.setFont(new java.awt.Font("Roboto", 0, 16)); // NOI18N
        bottomBG.setForeground(new java.awt.Color(0, 0, 0));
        bottomBG.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        bottomBG.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 20, 1, 20));
        bottomBG.setOpaque(true);
        mainPanel.add(bottomBG);
        bottomBG.setBounds(0, 180, 400, 50);

        getContentPane().add(mainPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 400, 230));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    
    private void closeDialog(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeDialog

        dispose();
    }//GEN-LAST:event_closeDialog
        
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel bodyText;
    private javax.swing.JLabel bottomBG;
    private javax.swing.JButton confirmButton;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel title;
    // End of variables declaration//GEN-END:variables
}
