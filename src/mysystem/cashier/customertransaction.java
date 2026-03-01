/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mysystem.cashier;

import config.AuthGuard;
import mysystem.admin.products;
import config.DBConnection;
import config.UserSession;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import mysystem.receipt;
import mysystem.login;
import mysystem.trackorder;

/**
 *
 * @author K
 */
public class customertransaction extends javax.swing.JFrame {
    
    int selectedBreadId;
    int saleID = 0;

    Color defaultColor = new Color(236, 240, 241);
    Color activeColor  = new Color(153, 51, 0);
    
    public customertransaction() {
        initComponents();
        loadProducts();
        setupCartTable();
        designTable(tblProducts);
        designTable(tblCart);
        AuthGuard.protect(this);
        
        JButton[] buttons = {
            userprofile, products,
            transaction, logout
        };

        for (JButton btn : buttons) {
            btn.setOpaque(true);
            btn.setContentAreaFilled(true);
            btn.setBorderPainted(false);
            btn.setBackground(defaultColor);
        }
    }

    private void resetMenuColors() {
    JButton[] buttons = {
        userprofile,
        products, 
        transaction,
        logout
    };

    for (JButton btn : buttons) {
        btn.setBackground(defaultColor);
    }
}
    
    public void setupCartTable(){

    DefaultTableModel cartModel = new DefaultTableModel();

    cartModel.setColumnIdentifiers(new String[]{
        "Bread ID",
        "Product Name",
        "Price",
        "Qty",
        "Total"
    });

    tblCart.setModel(cartModel);
}
    public void loadProducts(){
        
        DBConnection.updateExpiredProducts();
    try (Connection conn = DBConnection.connectDB()) {

        String sql = "SELECT id, product_name, price, stock, bread_type, expiration_date, status FROM tbl_products";
        PreparedStatement pst = conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
            "ID",
            "Product Name",
            "Price",
            "Stock",
            "Bread Type",
            "Expiration Date",
            "Status"
        });

        while(rs.next()){
            model.addRow(new Object[]{
                rs.getInt("id"),
                rs.getString("product_name"),
                rs.getDouble("price"),
                rs.getInt("stock"),
                rs.getString("bread_type"),
                rs.getString("expiration_date"),
                rs.getString("status")
            });
        }

        tblProducts.setModel(model);

    } catch(Exception e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}
    
    public void computeTotal(){

    double total = 0;

    DefaultTableModel model = (DefaultTableModel) tblCart.getModel();

    for(int i = 0; i < model.getRowCount(); i++){
        total += Double.parseDouble(model.getValueAt(i, 4).toString());
    }

    txtTotal.setText(String.valueOf(total));
}
    public void designTable(JTable table){

    // 🟤 SYSTEM COLORS
    Color primaryDark = new Color(60, 42, 33);     // sidebar brown
    Color accent = new Color(141, 110, 99);        // coffee accent
    Color lightBg = new Color(250, 245, 240);      // content bg
    Color alternate = new Color(240, 230, 220);    // zebra row

    table.setRowHeight(30);
    table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    table.setSelectionBackground(accent);
    table.setSelectionForeground(Color.WHITE);
    table.setGridColor(new Color(220,210,200));
    table.setShowGrid(true);
    table.setBackground(lightBg);

    // 🔥 HEADER STYLE
    JTableHeader header = table.getTableHeader();
    header.setFont(new Font("Segoe UI", Font.BOLD, 14));
    header.setBackground(primaryDark);
    header.setForeground(Color.WHITE);
    header.setOpaque(true);

    // 🎯 CENTER TEXT
    DefaultTableCellRenderer center = new DefaultTableCellRenderer();
    center.setHorizontalAlignment(SwingConstants.CENTER);

    for(int i=0;i<table.getColumnCount();i++){
        table.getColumnModel().getColumn(i).setCellRenderer(center);
    }

    // ✨ ZEBRA STRIPES
    table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){
        @Override
        public Component getTableCellRendererComponent(JTable table,Object value,
                boolean isSelected,boolean hasFocus,int row,int column){

            Component c = super.getTableCellRendererComponent(
                    table,value,isSelected,hasFocus,row,column);

            if(!isSelected){
                if(row % 2 == 0){
                    c.setBackground(lightBg);
                } else {
                    c.setBackground(alternate);
                }
            }

            setBorder(BorderFactory.createEmptyBorder(5,10,5,10));
            return c;
        }
    });
}
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        products = new javax.swing.JButton();
        transaction = new javax.swing.JButton();
        logout = new javax.swing.JButton();
        userprofile = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProducts = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblCart = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        txtQty = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtCash = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtTotal = new javax.swing.JTextField();
        btnAddToCart = new javax.swing.JButton();
        btnCheckout = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(102, 51, 0));

        jLabel2.setFont(new java.awt.Font("Century Gothic", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(240, 240, 240));
        jLabel2.setText("Transaction");

        products.setBackground(new java.awt.Color(204, 102, 0));
        products.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        products.setText("Products");
        products.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        products.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                productsMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                productsMouseEntered(evt);
            }
        });
        products.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productsActionPerformed(evt);
            }
        });

        transaction.setBackground(new java.awt.Color(204, 102, 0));
        transaction.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        transaction.setText("Transaction");
        transaction.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        transaction.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                transactionMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                transactionMouseEntered(evt);
            }
        });
        transaction.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                transactionActionPerformed(evt);
            }
        });

        logout.setBackground(new java.awt.Color(204, 102, 0));
        logout.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        logout.setText("LOG OUT");
        logout.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        logout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logoutMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                logoutMouseEntered(evt);
            }
        });
        logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutActionPerformed(evt);
            }
        });

        userprofile.setBackground(new java.awt.Color(204, 102, 0));
        userprofile.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        userprofile.setText("User Profile");
        userprofile.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        userprofile.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                userprofileMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                userprofileMouseEntered(evt);
            }
        });
        userprofile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                userprofileActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(products, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(transaction, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(logout, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(userprofile, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(70, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addGap(57, 57, 57)
                .addComponent(userprofile, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(products, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(transaction, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 243, Short.MAX_VALUE)
                .addComponent(logout, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 270, 570));

        tblProducts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblProducts.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblProductsMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblProducts);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 50, 690, 110));

        tblCart.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblCart);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 190, 690, 110));

        jLabel4.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(240, 240, 240));
        jLabel4.setText("Quantity");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 320, 70, 20));

        txtQty.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtQtyActionPerformed(evt);
            }
        });
        getContentPane().add(txtQty, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 350, 90, 30));

        jLabel7.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(240, 240, 240));
        jLabel7.setText("Cash");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 390, 70, 20));

        txtCash.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCashActionPerformed(evt);
            }
        });
        getContentPane().add(txtCash, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 420, 90, 30));

        jLabel6.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(240, 240, 240));
        jLabel6.setText("Total");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 460, 70, 20));

        txtTotal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTotalActionPerformed(evt);
            }
        });
        getContentPane().add(txtTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 490, 90, 30));

        btnAddToCart.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        btnAddToCart.setText("ADD TO CART");
        btnAddToCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddToCartActionPerformed(evt);
            }
        });
        getContentPane().add(btnAddToCart, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 320, -1, 30));

        btnCheckout.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        btnCheckout.setText("CHECKOUT");
        btnCheckout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckoutActionPerformed(evt);
            }
        });
        getContentPane().add(btnCheckout, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 320, -1, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Untitled design (3).jpg"))); // NOI18N
        jLabel1.setText("jLabel1");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 0, 710, 570));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void productsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_productsMouseClicked
        resetMenuColors();
        products.setBackground(activeColor);
    }//GEN-LAST:event_productsMouseClicked

    private void productsMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_productsMouseEntered
        resetMenuColors();
        products.setBackground(activeColor);
    }//GEN-LAST:event_productsMouseEntered

    private void productsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productsActionPerformed
        cashierproducts pro = new cashierproducts();
        pro.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_productsActionPerformed

    private void transactionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_transactionMouseClicked
        resetMenuColors();
        transaction.setBackground(activeColor);
    }//GEN-LAST:event_transactionMouseClicked

    private void transactionMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_transactionMouseEntered
        resetMenuColors();
        transaction.setBackground(activeColor);
    }//GEN-LAST:event_transactionMouseEntered

    private void transactionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_transactionActionPerformed

    }//GEN-LAST:event_transactionActionPerformed

    private void logoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseClicked
        resetMenuColors();
        logout.setBackground(activeColor);
    }//GEN-LAST:event_logoutMouseClicked

    private void logoutMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseEntered
        resetMenuColors();
        logout.setBackground(activeColor);
    }//GEN-LAST:event_logoutMouseEntered

    private void logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutActionPerformed
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to log out?",
            "Logout Confirmation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            login lg = new login();
            lg.setVisible(true);
            this.dispose();
        }
        // If NO is clicked, nothing happens
    }//GEN-LAST:event_logoutActionPerformed

    private void userprofileMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userprofileMouseClicked
        resetMenuColors();
        userprofile.setBackground(activeColor);
    }//GEN-LAST:event_userprofileMouseClicked

    private void userprofileMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userprofileMouseEntered
        resetMenuColors();
        userprofile.setBackground(activeColor);
    }//GEN-LAST:event_userprofileMouseEntered

    private void userprofileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_userprofileActionPerformed
        userdashboard to = new userdashboard();
        to.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_userprofileActionPerformed

    private void tblProductsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblProductsMouseClicked
        int row = tblProducts.getSelectedRow();

        selectedBreadId = Integer.parseInt(tblProducts.getValueAt(row, 0).toString());

    }//GEN-LAST:event_tblProductsMouseClicked

    private void txtQtyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtQtyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtQtyActionPerformed

    private void txtCashActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCashActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCashActionPerformed

    private void txtTotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTotalActionPerformed

    private void btnAddToCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddToCartActionPerformed
         int row = tblProducts.getSelectedRow();

        if(row == -1){
            JOptionPane.showMessageDialog(null,"Select product first!");
            return;
        }

        // GET VALUES FROM PRODUCT TABLE
        int breadId = Integer.parseInt(tblProducts.getValueAt(row, 0).toString());
        String name = tblProducts.getValueAt(row,1).toString();
        double price = Double.parseDouble(tblProducts.getValueAt(row,2).toString());
        int stock = Integer.parseInt(tblProducts.getValueAt(row,3).toString());
        String status = tblProducts.getValueAt(row,6).toString(); // Available / Expired

        if(txtQty.getText().isEmpty()){
        JOptionPane.showMessageDialog(null,"Enter quantity!");
        return;
    }
        int qty = Integer.parseInt(txtQty.getText());

        // ❌ CHECK STATUS
        if(!status.equalsIgnoreCase("Available")){
            JOptionPane.showMessageDialog(null,"This bread is not available!");
            return;
        }

        // ❌ CHECK STOCK
        if(qty > stock){
            JOptionPane.showMessageDialog(null,"Not enough stock!");
            return;
        }

        double total = price * qty;

        // ADD TO CART
        DefaultTableModel cartModel = (DefaultTableModel) tblCart.getModel();

        cartModel.addRow(new Object[]{
            breadId,
            name,
            price,
            qty,
            total
        });

        computeTotal();
    }//GEN-LAST:event_btnAddToCartActionPerformed

    private void btnCheckoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckoutActionPerformed
        try(Connection conn = DBConnection.connectDB()){

    DefaultTableModel cartModel = (DefaultTableModel) tblCart.getModel();

    if(cartModel.getRowCount() == 0){
        JOptionPane.showMessageDialog(null,"Cart is empty!");
        return;
    }

    if(txtCash.getText().isEmpty()){
        JOptionPane.showMessageDialog(null,"Enter cash amount!");
        return;
    }
    
    double totalSale = Double.parseDouble(txtTotal.getText());
    double cash = Double.parseDouble(txtCash.getText());
    
    if(cash < totalSale){
        JOptionPane.showMessageDialog(null,"Insufficient cash!");
        return;
    }

    double change = cash - totalSale;

    for(int i=0;i<cartModel.getRowCount();i++){

        int breadId = Integer.parseInt(cartModel.getValueAt(i,0).toString());
        int qty = Integer.parseInt(cartModel.getValueAt(i,3).toString());
        double total = Double.parseDouble(cartModel.getValueAt(i,4).toString());

        // SAVE SALE

        String sql = "INSERT INTO tbl_sales (id, r_id, quantity_sold, total_price, amount_paid, change, sale_date, remarks) " +
                     "VALUES (?, ?, ?, ?, ?, ?, datetime('now'), ?)";

        PreparedStatement pst = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        pst.setInt(1, breadId);
        pst.setInt(2, UserSession.id);
        pst.setInt(3, qty);
        pst.setDouble(4, total);
        pst.setDouble(5, cash);
        pst.setDouble(6, change);
        pst.setString(7, "PAID");

        pst.executeUpdate();

        ResultSet rs = pst.getGeneratedKeys();

        if(rs.next()){
            saleID = rs.getInt(1);  // ⭐ THIS is your OR NUMBER
        }
        // UPDATE STOCK
        String updateStock = "UPDATE tbl_products SET stock = stock - ? WHERE id = ?";

        DBConnection.addRecord(updateStock,
            qty,
            breadId
        );
    }

    JOptionPane.showMessageDialog(null,"Transaction Complete!");
    
    receipt rc = new receipt(cartModel, totalSale, cash, change, saleID);
    rc.setVisible(true);

    cartModel.setRowCount(0);
    txtTotal.setText("0");
    txtCash.setText("");

    loadProducts();
    

} catch(Exception e){
    JOptionPane.showMessageDialog(null,e.getMessage());
}
    }//GEN-LAST:event_btnCheckoutActionPerformed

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
            java.util.logging.Logger.getLogger(customertransaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(customertransaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(customertransaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(customertransaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new customertransaction().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddToCart;
    private javax.swing.JButton btnCheckout;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton logout;
    private javax.swing.JButton products;
    private javax.swing.JTable tblCart;
    private javax.swing.JTable tblProducts;
    private javax.swing.JButton transaction;
    private javax.swing.JTextField txtCash;
    private javax.swing.JTextField txtQty;
    private javax.swing.JTextField txtTotal;
    private javax.swing.JButton userprofile;
    // End of variables declaration//GEN-END:variables
}
