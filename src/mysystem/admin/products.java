package mysystem.admin;

import mysystem.admin.managestaff;
import mysystem.admin.dashboard;
import config.AuthGuard;
import config.DBConnection;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import mysystem.login;

/**
 *
 * @author K
 */
public class products extends javax.swing.JFrame {
    
    Color defaultColor = new Color(236, 240, 241);   // light gray
    Color activeColor  = new Color(153, 51, 0);      // YOUR color

    public products() {
        initComponents();
        loadProducts();
        designTable(productTable);
        txtID.setEditable(false);
        txtID.setBackground(new Color(230,230,230));
        designTextField(txtProduct);
        designTextField(txtBreadType);
        designTextField(txtPrice);
        designTextField(txtStock);
        designTextField(txtExpirationDate);
        designTextField(txtID);
        designButton(btnAdd);
        designButton(btnUpdate);
        designButton(btnDelete);
        AuthGuard.protect(this);
        
        JButton[] buttons = { userprofile, products, transaction, reports, managestaff, logout };

        for (JButton btn : buttons) {
            btn.setOpaque(true);
            btn.setContentAreaFilled(true);
            btn.setBorderPainted(false);
            btn.setBackground(defaultColor);
           
}

      
    }
    
    public void loadProducts(){
        
        updateProductStatus();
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

        productTable.setModel(model);

    } catch(Exception e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}
    
     private void resetMenuColors() {
    JButton[] buttons = {
        userprofile, // Dashboard
        products, // Users
        transaction,
        reports,
        managestaff,
        logout// Settings
    };

    for (JButton btn : buttons) {
        btn.setBackground(defaultColor);
    }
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
    
    public void designTextField(javax.swing.JTextField txt){

    txt.setBackground(new Color(250,245,240));
    txt.setForeground(new Color(60,42,33));
    txt.setFont(new Font("Segoe UI", Font.PLAIN, 13));

    txt.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(141,110,99),1,true),
        BorderFactory.createEmptyBorder(5,10,5,10)
    ));
}
    
    public void designButton(javax.swing.JButton btn){

    btn.setFocusPainted(false);
    btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
    btn.setForeground(Color.WHITE);
    btn.setBackground(new Color(141,110,99));
    btn.setBorder(BorderFactory.createEmptyBorder(8,20,8,20));
    btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

    btn.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            btn.setBackground(new Color(102,51,0)); // hover
        }
        public void mouseExited(java.awt.event.MouseEvent evt) {
            btn.setBackground(new Color(141,110,99)); // normal
        }
    });
}
    
    public void clearFields(){
    txtID.setText("");
    txtProduct.setText("");
    txtBreadType.setText("");
    txtPrice.setText("");
    txtStock.setText("");
    txtExpirationDate.setText("");
}
    
    public void updateProductStatus(){

    String sql = "UPDATE tbl_products SET status = " +
                 "CASE " +
                 "WHEN expiration_date < DATE('now') THEN 'Expired' " +
                 "ELSE 'Available' " +
                 "END";

    DBConnection.addRecord(sql);
}
        
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel9 = new javax.swing.JLabel();
        txtProduct = new javax.swing.JTextField();
        txtPrice = new javax.swing.JTextField();
        txtStock = new javax.swing.JTextField();
        txtExpirationDate = new javax.swing.JTextField();
        txtID = new javax.swing.JTextField();
        txtBreadType = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        productTable = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        products = new javax.swing.JButton();
        transaction = new javax.swing.JButton();
        reports = new javax.swing.JButton();
        managestaff = new javax.swing.JButton();
        logout = new javax.swing.JButton();
        userprofile = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        jLabel9.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel9.setText("Status:");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtProductActionPerformed(evt);
            }
        });
        getContentPane().add(txtProduct, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 60, 120, 30));

        txtPrice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPriceActionPerformed(evt);
            }
        });
        getContentPane().add(txtPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 60, 120, 30));

        txtStock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStockActionPerformed(evt);
            }
        });
        getContentPane().add(txtStock, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 140, 120, 30));

        txtExpirationDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtExpirationDateActionPerformed(evt);
            }
        });
        getContentPane().add(txtExpirationDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 140, 120, 30));

        txtID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIDActionPerformed(evt);
            }
        });
        getContentPane().add(txtID, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 60, 120, 30));

        txtBreadType.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBreadTypeActionPerformed(evt);
            }
        });
        getContentPane().add(txtBreadType, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 60, 120, 30));

        jLabel3.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel3.setText("Price:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 30, -1, -1));

        jLabel4.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel4.setText("Expiration Date:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 110, -1, -1));

        jLabel5.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel5.setText("Quantity:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 110, -1, -1));

        jLabel6.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel6.setText("ID:");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 30, -1, -1));

        jLabel7.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel7.setText("Product Name:");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 30, -1, -1));

        jLabel10.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel10.setText("Bread Type:");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 30, -1, -1));

        btnAdd.setText("ADD");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        getContentPane().add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 200, 110, 30));

        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });
        getContentPane().add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 200, 110, 30));

        btnDelete.setText("DELETE");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });
        getContentPane().add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 200, 110, 30));

        productTable.setModel(new javax.swing.table.DefaultTableModel(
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
        productTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                productTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(productTable);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 240, 690, 310));

        jPanel1.setBackground(new java.awt.Color(102, 51, 0));

        jLabel2.setFont(new java.awt.Font("Century Gothic", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(240, 240, 240));
        jLabel2.setText("Products");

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

        reports.setBackground(new java.awt.Color(204, 102, 0));
        reports.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        reports.setText("Reports");
        reports.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        reports.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                reportsMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                reportsMouseEntered(evt);
            }
        });
        reports.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reportsActionPerformed(evt);
            }
        });

        managestaff.setBackground(new java.awt.Color(204, 102, 0));
        managestaff.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        managestaff.setText("Manage Staff");
        managestaff.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        managestaff.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                managestaffMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                managestaffMouseEntered(evt);
            }
        });
        managestaff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                managestaffActionPerformed(evt);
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
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(transaction, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(reports, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(managestaff, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(logout, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(userprofile, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(products, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addComponent(jLabel2)))
                .addContainerGap(70, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addGap(57, 57, 57)
                .addComponent(userprofile, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(products, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(transaction, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(reports, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(managestaff, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 127, Short.MAX_VALUE)
                .addComponent(logout, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 270, 570));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Untitled design (3).jpg"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 980, 570));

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
        transaction db = new transaction();
        db.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_transactionActionPerformed

    private void reportsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportsMouseClicked
        resetMenuColors();
        reports.setBackground(activeColor);
    }//GEN-LAST:event_reportsMouseClicked

    private void reportsMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportsMouseEntered
        resetMenuColors();
        reports.setBackground(activeColor);
    }//GEN-LAST:event_reportsMouseEntered

    private void reportsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reportsActionPerformed
        reports ts = new reports();
        ts.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_reportsActionPerformed

    private void managestaffMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_managestaffMouseClicked
        resetMenuColors();
        managestaff.setBackground(activeColor);
    }//GEN-LAST:event_managestaffMouseClicked

    private void managestaffMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_managestaffMouseEntered
        resetMenuColors();
        managestaff.setBackground(activeColor);
    }//GEN-LAST:event_managestaffMouseEntered

    private void managestaffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_managestaffActionPerformed
        managestaff cs = new managestaff();
        cs.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_managestaffActionPerformed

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
        dashboard db = new dashboard();
        db.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_userprofileActionPerformed

    private void txtProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtProductActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtProductActionPerformed

    private void txtPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPriceActionPerformed

    private void txtStockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStockActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStockActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
       String sql = "INSERT INTO tbl_products (product_name, bread_type, price, stock, expiration_date) VALUES (?, ?, ?, ?, ?)";

        DBConnection.addRecord(sql,
            txtProduct.getText(),
            txtBreadType.getText(),
            txtPrice.getText(),
            txtStock.getText(),
            txtExpirationDate.getText()
        );

        JOptionPane.showMessageDialog(null, "Bread Added Successfully!");
        loadProducts(); // ✅ refresh table
        clearFields();
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        try {

        String sql = "DELETE FROM tbl_products WHERE id=?";

        Connection conn = DBConnection.connectDB();
        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setInt(1, Integer.parseInt(txtID.getText())); // ✅ USE ID

        pst.executeUpdate();

        JOptionPane.showMessageDialog(null, "Product Deleted!");
        loadProducts();
        clearFields();

    } catch(Exception e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void productTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_productTableMouseClicked
        int row = productTable.getSelectedRow();

        txtID.setText(productTable.getValueAt(row, 0).toString());
        txtProduct.setText(productTable.getValueAt(row, 1).toString());
        txtPrice.setText(productTable.getValueAt(row, 2).toString());
        txtStock.setText(productTable.getValueAt(row, 3).toString());
        txtBreadType.setText(productTable.getValueAt(row, 4).toString());
        txtExpirationDate.setText(productTable.getValueAt(row, 5).toString());
    }//GEN-LAST:event_productTableMouseClicked

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
         try {

        String sql = "UPDATE tbl_products SET product_name=?, bread_type=?, price=?, stock=?, expiration_date=? WHERE id=?";

        Connection conn = DBConnection.connectDB();
        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, txtProduct.getText());
        pst.setString(2, txtBreadType.getText());
        pst.setDouble(3, Double.parseDouble(txtPrice.getText()));
        pst.setInt(4, Integer.parseInt(txtStock.getText()));
        pst.setString(5, txtExpirationDate.getText());
        pst.setInt(6, Integer.parseInt(txtID.getText())); // ✅ correct ID

        pst.executeUpdate();

        JOptionPane.showMessageDialog(null, "Product Updated!");
        loadProducts();
        clearFields();

    } catch(Exception e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void txtExpirationDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtExpirationDateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtExpirationDateActionPerformed

    private void txtIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIDActionPerformed

    private void txtBreadTypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBreadTypeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBreadTypeActionPerformed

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
            java.util.logging.Logger.getLogger(products.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(products.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(products.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(products.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new products().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton logout;
    private javax.swing.JButton managestaff;
    private javax.swing.JTable productTable;
    private javax.swing.JButton products;
    private javax.swing.JButton reports;
    private javax.swing.JButton transaction;
    private javax.swing.JTextField txtBreadType;
    private javax.swing.JTextField txtExpirationDate;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtPrice;
    private javax.swing.JTextField txtProduct;
    private javax.swing.JTextField txtStock;
    private javax.swing.JButton userprofile;
    // End of variables declaration//GEN-END:variables
}
