
package mysystem;

import config.UserSession;
import java.awt.Font;
import javax.swing.table.DefaultTableModel;

public class receipt extends javax.swing.JFrame {
    
    int saleID = 0;

    String STORE_NAME = "Bread Sales Tracker";
    String STORE_ADDRESS = "Bugtong,Pio V. Corpus, Masbate";
    String STORE_CONTACT = "0912-345-6789";
    
    public receipt() {
        initComponents();
        txtReceipt.setEditable(false); // Cannot type
        txtReceipt.setFocusable(false); // Cannot focus/cursor
        txtReceipt.setCaretPosition(0); // Move caret to start
        txtReceipt.setHighlighter(null); // Disable text selection if needed
        
        txtReceipt.addKeyListener(new java.awt.event.KeyAdapter() {
        @Override
        public void keyTyped(java.awt.event.KeyEvent e) {
            e.consume(); // ignore typing
        }

        @Override
        public void keyPressed(java.awt.event.KeyEvent e) {
            e.consume(); // ignore keys like delete/backspace
        }

        @Override
        public void keyReleased(java.awt.event.KeyEvent e) {
            e.consume();
        }
});
        
        btnPrint = new javax.swing.JButton();
        btnPrint.setText("Print Receipt");
        btnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrintActionPerformed(evt);
            }
        });
        getContentPane().add(btnPrint, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 500, 150, 30));
    }
    
    public receipt(DefaultTableModel cartModel, double totalSale, double cash, double change, int saleID) {
    initComponents();
    generateReceipt(cartModel, totalSale, cash, change, saleID);
}    
    
    public void generateReceipt(DefaultTableModel cartModel, double totalSale, double cash, double change, int saleID) {

    // 1️⃣ Set monospaced font for alignment
    txtReceipt.setFont(new java.awt.Font("Monospaced", Font.PLAIN, 12));

    StringBuilder receipt = new StringBuilder();

    // 2️⃣ Header
    receipt.append("          ").append(STORE_NAME).append("\n");
    receipt.append("        ").append(STORE_ADDRESS).append("\n");
    receipt.append("        Contact: ").append(STORE_CONTACT).append("\n");
    receipt.append("===============================================\n");
    receipt.append("OR No: ").append(String.format("%05d", saleID)).append("\n");
    receipt.append("Customer: ").append(UserSession.fname).append("\n");
    receipt.append("===============================================\n");

    // 3️⃣ Table Header
    receipt.append(String.format("%-20s %5s %10s\n", "Item", "Qty", "Total"));
    receipt.append("-----------------------------------------------\n");

    // 4️⃣ Loop through cart items
    for (int i = 0; i < cartModel.getRowCount(); i++) {
        String name = cartModel.getValueAt(i, 1).toString();
        int qty = Integer.parseInt(cartModel.getValueAt(i, 3).toString());
        double itemTotal = Double.parseDouble(cartModel.getValueAt(i, 4).toString());

        // Truncate long product names to 20 chars
        if (name.length() > 20) name = name.substring(0, 20);

        // Format line with left-aligned name, right-aligned numbers
        receipt.append(String.format("%-20s %5d %10.2f\n", name, qty, itemTotal));
    }

    // 5️⃣ Totals
    receipt.append("-----------------------------------------------\n");
    receipt.append(String.format("%-20s %5s %10.2f\n", "TOTAL", "", totalSale));
    receipt.append(String.format("%-20s %5s %10.2f\n", "CASH", "", cash));
    receipt.append(String.format("%-20s %5s %10.2f\n", "CHANGE", "", change));
    receipt.append("===============================================\n");
    receipt.append("       Thank you for buying!\n");

    // 6️⃣ Set receipt text
    txtReceipt.setText(receipt.toString());
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnPrint = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtReceipt = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnPrint.setText("Print");
        btnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrintActionPerformed(evt);
            }
        });
        getContentPane().add(btnPrint, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 490, 110, 40));

        txtReceipt.setColumns(20);
        txtReceipt.setRows(5);
        jScrollPane1.setViewportView(txtReceipt);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 50, 360, 430));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Untitled design (3).jpg"))); // NOI18N
        jLabel1.setText("jLabel1");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 980, 570));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrintActionPerformed
    try {
        boolean complete = txtReceipt.print();
        if (complete) {
            javax.swing.JOptionPane.showMessageDialog(this, "Receipt Printed Successfully!");
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Printing Cancelled");
        }
    } catch (java.awt.print.PrinterException ex) {
        javax.swing.JOptionPane.showMessageDialog(this, "Printing Failed: " + ex.getMessage());
    
}
    }//GEN-LAST:event_btnPrintActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new receipt().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnPrint;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txtReceipt;
    // End of variables declaration//GEN-END:variables
}
