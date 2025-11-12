/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package forms.Receipt;

import controller.Controller;
import domain.*;
import forms.FormMode;
import static forms.FormMode.EDIT;
import static forms.FormMode.INSERT;
import static forms.FormMode.VIEW;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;
import tablemodels.TableModelReceiptItem;

/**
 *
 * @author Milan
 */
public class FrmReceiptDetails extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmReceiptDetails.class.getName());
    private static Receipt parentReceipt = null;
    private List<ReceiptItem> items;
    private static FormMode mode;
    /**
     * Creates new form FrmReceiptEdit
     */
    public FrmReceiptDetails(java.awt.Dialog parent, boolean modal) throws Exception {
        super(parent, modal);
        this.parentReceipt = new Receipt();
        this.parentReceipt.setIdReceipt(-1);
        mode = INSERT;
        this.items = new ArrayList<>();
        fillComponents();
        
    }
    
    public FrmReceiptDetails(java.awt.Dialog parent, boolean modal, Receipt parentReceipt, FormMode mode) throws Exception {
        super(parent, modal);
        this.parentReceipt = parentReceipt;
        this.mode = mode;
        this.items = parentReceipt.getItems();
        System.out.println(this.items);
        fillComponents();
        
    }
    
    public void addItem(ReceiptItem item){
        items.add(item);
    }
    
    public void removeItem(ReceiptItem item){
        items.remove(item);
    }
    
    public void fillComponents() throws Exception{
        initComponents();
        setLocationRelativeTo(null);
        
        
        List<Customer> listCustomer = Controller.getInstance().getAllCustomers();
        List<Employee> listEmployee = Controller.getInstance().getAllEmployees();
        for (Employee employee : listEmployee) {
            cbEmployee.addItem(employee);
        }
        for (Customer customer : listCustomer) {
            cbCustomer.addItem(customer);
        }
        if(mode != INSERT){
            System.out.println("Filled components for receipt: "+parentReceipt);
            txtDate.setText(parentReceipt.getTimestamp().toString());
            cbCustomer.setSelectedItem(parentReceipt.getCustomer());
            cbEmployee.setSelectedItem(parentReceipt.getEmployee());
            btnInsert.setText("Save Receipt");
            LocalDateTime timestamp = parentReceipt.getTimestamp();
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
            txtDate.setText(timestamp.format(dateFormatter));
            txtTime.setText(timestamp.format(timeFormatter));
        } else {
            btnInsert.setText("Insert Receipt");
            btnEnableEditing.setVisible(false);
            btnDelete.setVisible(false);
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
            txtDate.setText(now.format(dateFormatter));
            txtTime.setText(now.format(timeFormatter));
        }
        
        if(mode == VIEW){
            jTable1.setEnabled(false);
            txtDate.setEnabled(false);
            txtTime.setEnabled(false);
            cbCustomer.setEnabled(false);
            cbEmployee.setEnabled(false);
            btnAdd.setVisible(false);
            btnInsert.setVisible(false);
            btnRemove.setVisible(false);
            btnDelete.setVisible(false);
        }
        
        cbCustomer.addActionListener(e -> {
            try {
                updateTableModel();
            } catch (Exception ex) {
                System.getLogger(FrmReceiptDetails.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        });
        
        updateTableModel();
    }
    
    public void updateTableModel() throws Exception{
        TableModelReceiptItem tm =new TableModelReceiptItem(items);
        tm.setOnTableEditedListener(() -> {
            try {
                updateTableModel();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        jTable1.setModel(tm);
        double totalPrice = 0;
        for (ReceiptItem item : items) {
            totalPrice+=item.getPrice()*item.getAmount();
        }
        int discount = (int) ((Customer) cbCustomer.getSelectedItem()).getCustomerType().getDiscount();
        lblTotalPrice.setText(String.valueOf(totalPrice*(100-discount)/100));
        lblDiscount.setText(String.valueOf(discount));
        
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton2 = new javax.swing.JButton();
        cbEmployee = new javax.swing.JComboBox<>();
        cbCustomer = new javax.swing.JComboBox<>();
        txtDate = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblDiscount = new javax.swing.JLabel();
        btnRemove = new javax.swing.JButton();
        btnAdd = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        lblTotalPrice = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        btnInsert = new javax.swing.JButton();
        btnEnableEditing = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        txtTime = new javax.swing.JTextField();

        jButton2.setText("jButton2");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        cbCustomer.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                cbCustomerPropertyChange(evt);
            }
        });

        txtDate.setText("2000-01-01T00:00:00");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

        jLabel2.setText("Date:");

        jLabel3.setText("Customer:");

        jLabel4.setText("Employee:");

        lblDiscount.setText("0");

        btnRemove.setText("Remove");
        btnRemove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoveActionPerformed(evt);
            }
        });

        btnAdd.setText("Add");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });

        jLabel7.setText("Discount:");

        lblTotalPrice.setText("0");

        jLabel9.setText("Total Price:");

        btnInsert.setText("Insert Receipt");
        btnInsert.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInsertActionPerformed(evt);
            }
        });

        btnEnableEditing.setText("Enable Editing");
        btnEnableEditing.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEnableEditingActionPerformed(evt);
            }
        });

        btnDelete.setText("Delete");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        jLabel1.setText("Time:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnEnableEditing)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnDelete)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnInsert))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(btnRemove)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnAdd)
                                .addGap(18, 18, 18)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(7, 7, 7)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                            .addComponent(jLabel7)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(lblDiscount))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                            .addComponent(jLabel9)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(lblTotalPrice)))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel3)
                                            .addComponent(jLabel4))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(cbEmployee, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(cbCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtDate, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 8, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1)
                            .addComponent(txtTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(cbCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbEmployee, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addGap(34, 34, 34)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblDiscount)
                            .addComponent(jLabel7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblTotalPrice)
                            .addComponent(jLabel9)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAdd)
                            .addComponent(btnRemove))))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnInsert, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEnableEditing)
                    .addComponent(btnDelete))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        try {
            FrmReceiptAddItem frmReceiptAddItem = new FrmReceiptAddItem(this, true, parentReceipt);
            frmReceiptAddItem.setVisible(true);
        } catch (Exception ex) {
            System.getLogger(FrmReceiptDetails.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnInsertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInsertActionPerformed
        try{
            if(mode == EDIT){
                parentReceipt.setTimestamp(checkDate(txtDate.getText(), txtTime.getText()));
                parentReceipt.setCustomer((Customer) cbCustomer.getSelectedItem());
                parentReceipt.setEmployee((Employee) cbEmployee.getSelectedItem());
                parentReceipt.setItems(items);
                parentReceipt.setDiscount();
                parentReceipt.setTotalAmount();
                Controller.getInstance().updateReceipt(parentReceipt);
           
            } else if(mode == INSERT) {
                Receipt newReceipt = new Receipt();
                newReceipt.setTimestamp(checkDate(txtDate.getText(), txtTime.getText()));
                newReceipt.setCustomer((Customer) cbCustomer.getSelectedItem());
                newReceipt.setEmployee((Employee) cbEmployee.getSelectedItem());
                newReceipt.setItems(items);
                newReceipt.setDiscount();
                newReceipt.setTotalAmount();
                Controller.getInstance().insertReceipt(newReceipt);
            }
            FrmReceipt parent = (FrmReceipt) getParent();
            JOptionPane.showMessageDialog(this, "System saved the receipt.", "Info", JOptionPane.INFORMATION_MESSAGE);
            parent.updateTableModel();
            dispose();
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this, "System couldn't save the receipt.", "Error", JOptionPane.ERROR_MESSAGE);
            System.getLogger(FrmReceiptDetails.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);

        }
    }//GEN-LAST:event_btnInsertActionPerformed

    private LocalDateTime checkDate(String dateText, String timeText) throws Exception{
        if (!dateText.isEmpty() && !timeText.isEmpty()) {
        String dateRegex = "^([0-2][0-9]|3[0-1])\\.(0[1-9]|1[0-2])\\.\\d{4}\\.$";
        String timeRegex = "^([0-1][0-9]|2[0-3]):[0-5][0-9]$";

        if (Pattern.matches(dateRegex, dateText) && Pattern.matches(timeRegex, timeText)) {
            try {
                    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                    LocalDate date = LocalDate.parse(dateText.substring(0, dateText.length() - 1), dateFormatter);

                    DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
                    LocalTime time = LocalTime.parse(timeText, timeFormatter);

                    LocalDateTime timestamp = LocalDateTime.of(date, time);

                    return timestamp;
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date or time format.");
                }
            } else {
                throw new IllegalArgumentException("Date must be dd.MM.yyyy. and time must be hh:mm");
            }
        }
        throw new Exception("Date and time cannot be empty");
    }
    
    private void btnRemoveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveActionPerformed
        try{
            int row = jTable1.getSelectedRow();

            if (row >= 0) {
                TableModelReceiptItem tm = (TableModelReceiptItem) jTable1.getModel();
                ReceiptItem item = tm.getItems().get(row);
                removeItem(item);
                updateTableModel();
            }
        } catch (Exception ex) {
            
        }
    }//GEN-LAST:event_btnRemoveActionPerformed

    private void cbCustomerPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_cbCustomerPropertyChange
        try {
            
        } catch (Exception ex) {
            System.getLogger(FrmReceiptDetails.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_cbCustomerPropertyChange

    private void btnEnableEditingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnableEditingActionPerformed
        jTable1.setEnabled(true);
        txtDate.setEnabled(true);
        txtTime.setEnabled(true);
        cbCustomer.setEnabled(true);
        cbEmployee.setEnabled(true);
        btnAdd.setVisible(true);
        btnInsert.setVisible(true);
        btnRemove.setVisible(true);
        btnDelete.setVisible(true);
        btnEnableEditing.setVisible(false);
        mode = EDIT;
    }//GEN-LAST:event_btnEnableEditingActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        try {
            Controller.getInstance().deleteReceipt(parentReceipt);
            FrmReceipt parent = (FrmReceipt) getParent();
            parent.updateTableModel();
            dispose();
        } catch (IOException ex) {
            System.getLogger(FrmReceiptDetails.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (Exception ex) {
            System.getLogger(FrmReceiptDetails.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    FrmReceiptDetails dialog = new FrmReceiptDetails(new javax.swing.JDialog(), true, parentReceipt, mode);
                    dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                        @Override
                        public void windowClosing(java.awt.event.WindowEvent e) {
                            System.exit(0);
                        }
                    });
                    dialog.setVisible(true);
                } catch (Exception ex) {
                    System.getLogger(FrmReceiptDetails.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnEnableEditing;
    private javax.swing.JButton btnInsert;
    private javax.swing.JButton btnRemove;
    private javax.swing.JComboBox<Customer> cbCustomer;
    private javax.swing.JComboBox<Employee> cbEmployee;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblDiscount;
    private javax.swing.JLabel lblTotalPrice;
    private javax.swing.JTextField txtDate;
    private javax.swing.JTextField txtTime;
    // End of variables declaration//GEN-END:variables
}
