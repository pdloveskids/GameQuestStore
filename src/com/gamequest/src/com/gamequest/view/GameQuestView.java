package com.gamequest.view;

import com.gamequest.controller.GameController;
import com.gamequest.model.GameModel;
import com.gamequest.view.LoginPanel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class GameQuestView extends javax.swing.JFrame {
    // These connect our screen to the Brain (Controller) and the Login screen
    private GameController controller;
    private LoginPanel login;   
    
    /**
     * The Constructor: This sets up the window as soon as the app starts.
     */
    public GameQuestView() {
        initComponents(); // Build all the buttons and text boxes
        login = new LoginPanel(); 
        pnlMain.add(login, "login"); // Add the login screen to our "stack" of pages
        pnlMain.add(tabPaneMain, "dashboard"); // Add the main dashboard to the "stack"
        
        controller = new GameController(this); // Tell the Brain which screen to talk to
        controller.initializeEventListeners(); // Start listening for button clicks
        
        // Show the login page first
        java.awt.CardLayout cl = (java.awt.CardLayout) pnlMain.getLayout();
        cl.show(pnlMain, "login");
    }
    // --- BUTTON ACTIONS ---
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jScrollPane2 = new javax.swing.JScrollPane();
        jEditorPane1 = new javax.swing.JEditorPane();
        jScrollPane3 = new javax.swing.JScrollPane();
        jEditorPane2 = new javax.swing.JEditorPane();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTextPane1 = new javax.swing.JTextPane();
        pnlMain = new javax.swing.JPanel();
        tabPaneMain = new javax.swing.JTabbedPane();
        pnlHome = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        lblTotalGames = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        pnlManage = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtGameId = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtGameName = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        cmbGenre = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txtPrice = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        cmbRating = new javax.swing.JComboBox<>();
        pnlView = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblGames = new javax.swing.JTable();
        pnlTools = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnClearSearch = new javax.swing.JButton();
        cmbSort = new javax.swing.JComboBox<>();

        jScrollPane2.setViewportView(jEditorPane1);

        jScrollPane3.setViewportView(jEditorPane2);

        jScrollPane4.setViewportView(jTextPane1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("GameQuest - Your Ultimate Game Store");
        setMinimumSize(new java.awt.Dimension(1000, 700));
        setResizable(false);

        pnlMain.setBackground(new java.awt.Color(102, 255, 255));
        pnlMain.setForeground(new java.awt.Color(255, 255, 255));
        pnlMain.setLayout(new java.awt.CardLayout());

        pnlHome.setBackground(new java.awt.Color(32, 56, 84));
        pnlHome.setLayout(new java.awt.GridBagLayout());

        jLabel6.setFont(new java.awt.Font("Rockwell Condensed", 0, 48)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 255, 255));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("GAMEQUEST INVENTORY SYSTEM");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.ipady = -8;
        gridBagConstraints.insets = new java.awt.Insets(18, 179, 0, 0);
        pnlHome.add(jLabel6, gridBagConstraints);

        lblTotalGames.setFont(new java.awt.Font("Rockwell Condensed", 0, 36)); // NOI18N
        lblTotalGames.setForeground(new java.awt.Color(0, 255, 255));
        lblTotalGames.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTotalGames.setText("Total Games in Catalog: 0");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.insets = new java.awt.Insets(24, 292, 0, 0);
        pnlHome.add(lblTotalGames, gridBagConstraints);

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/gamequest/view/250x250.png"))); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.ipady = 24;
        gridBagConstraints.insets = new java.awt.Insets(53, 313, 61, 0);
        pnlHome.add(jLabel10, gridBagConstraints);

        jLabel8.setBackground(new java.awt.Color(102, 255, 255));
        jLabel8.setFont(new java.awt.Font("Rockwell Condensed", 0, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 255, 255));
        jLabel8.setText("Manage your stock, update prices, and organize your collection with ease.");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 5;
        gridBagConstraints.insets = new java.awt.Insets(12, 151, 0, 183);
        pnlHome.add(jLabel8, gridBagConstraints);

        jLabel9.setFont(new java.awt.Font("Rockwell Condensed", 0, 48)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(102, 255, 255));
        jLabel9.setText("WELCOME TO");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.insets = new java.awt.Insets(40, 334, 0, 0);
        pnlHome.add(jLabel9, gridBagConstraints);

        tabPaneMain.addTab("Home", pnlHome);

        pnlManage.setBackground(new java.awt.Color(0, 0, 0));
        pnlManage.setForeground(new java.awt.Color(255, 255, 255));
        pnlManage.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        pnlManage.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(0, 255, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 255, 255));
        jLabel1.setText("Game ID :");
        pnlManage.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 130, -1, -1));
        pnlManage.add(txtGameId, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 130, 390, -1));

        jLabel3.setBackground(new java.awt.Color(0, 255, 255));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 255, 255));
        jLabel3.setText("Game Name:");
        pnlManage.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 170, -1, -1));

        txtGameName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtGameNameActionPerformed(evt);
            }
        });
        pnlManage.add(txtGameName, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 170, 390, -1));

        jLabel2.setBackground(new java.awt.Color(0, 255, 255));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 255, 255));
        jLabel2.setText("Genre:");
        pnlManage.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 210, -1, -1));

        cmbGenre.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Action", "Adventure", "RPG", "Simulation", "Sports", "Stratergy" }));
        pnlManage.add(cmbGenre, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 210, 390, -1));

        jLabel4.setBackground(new java.awt.Color(0, 255, 255));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 255, 255));
        jLabel4.setText("Rating :");
        pnlManage.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 290, -1, -1));
        pnlManage.add(txtPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 250, 390, -1));

        btnAdd.setBackground(new java.awt.Color(102, 255, 102));
        btnAdd.setText("Add Game");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        pnlManage.add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 370, 390, -1));

        btnDelete.setBackground(new java.awt.Color(255, 51, 51));
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("Delete Game");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });
        pnlManage.add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 450, 230, -1));

        btnUpdate.setBackground(new java.awt.Color(51, 255, 51));
        btnUpdate.setText("Update Game");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });
        pnlManage.add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 410, 330, -1));

        jLabel7.setBackground(new java.awt.Color(0, 255, 255));
        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 255, 255));
        jLabel7.setText("Price ($):");
        pnlManage.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 250, -1, -1));

        cmbRating.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5" }));
        cmbRating.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbRatingActionPerformed(evt);
            }
        });
        pnlManage.add(cmbRating, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 290, 390, -1));

        tabPaneMain.addTab("Manage Games", pnlManage);

        tblGames.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Game ID", "Game Name", "Genre", "Price ($)", "Rating"
            }
        ));
        tblGames.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblGamesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblGames);

        jLabel5.setText("Search Game:");
        jLabel5.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        pnlTools.add(jLabel5);

        txtSearch.setColumns(5);
        txtSearch.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSearchActionPerformed(evt);
            }
        });
        pnlTools.add(txtSearch);

        btnSearch.setText("Search");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });
        pnlTools.add(btnSearch);

        btnClearSearch.setText("Clear Search");
        btnClearSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearSearchActionPerformed(evt);
            }
        });
        pnlTools.add(btnClearSearch);

        cmbSort.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sort A-Z", "Sort Z-A", "Price: Low to High", "Price: High to Low" }));
        cmbSort.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbSortActionPerformed(evt);
            }
        });
        pnlTools.add(cmbSort);

        javax.swing.GroupLayout pnlViewLayout = new javax.swing.GroupLayout(pnlView);
        pnlView.setLayout(pnlViewLayout);
        pnlViewLayout.setHorizontalGroup(
            pnlViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 913, Short.MAX_VALUE)
            .addComponent(pnlTools, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlViewLayout.setVerticalGroup(
            pnlViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlViewLayout.createSequentialGroup()
                .addComponent(pnlTools, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 591, Short.MAX_VALUE))
        );

        tabPaneMain.addTab("View Inventory", pnlView);

        pnlMain.add(tabPaneMain, "dashboard");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlMain, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlMain, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtGameNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtGameNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtGameNameActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        try {
            // 1. Grab the text the user typed in the boxes
            String idText = txtGameId.getText().trim();
            String name = txtGameName.getText().trim();
            String priceText = txtPrice.getText().trim();
            
            // 2. Safety Check: Don't allow empty names
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Game Name cannot be empty!");
                return;
            }

            // 3. Change text into numbers so the computer can do math
            int id = Integer.parseInt(idText);
            double price = Double.parseDouble(priceText);
            String genre = cmbGenre.getSelectedItem().toString();
            int rating = Integer.parseInt(cmbRating.getSelectedItem().toString());

            // 4. Safety Check: Don't allow negative prices
            if (price < 0) {
                JOptionPane.showMessageDialog(this, "Price cannot be negative!");
                return;
            }

            // 5. Build a new 'Game' and ask the Brain to save it
            GameModel newGame = new GameModel(id, name, genre, price, rating);
            boolean success = controller.addGame(newGame);

            // 6. If the Brain says okay, clear the boxes and refresh the table
            if (success) {
                JOptionPane.showMessageDialog(this, name + " added to inventory!");
                updateTable();
                clearFields();
            }

        } catch (NumberFormatException e) {
            // This stops the app from crashing if someone types "ABC" in the Price box
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for ID and Price!");
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        String searchText = txtSearch.getText().trim();
    
        if (searchText.isEmpty()) {
            updateTable(); // If box is empty, show everything
            return;
        }
    
        // Ask the Brain to find the matching games
        List<GameModel> results = controller.searchGames(searchText);
        
        // Clear the table and only show the matches
        DefaultTableModel model = (DefaultTableModel) tblGames.getModel();
        model.setRowCount(0);
        
        for (GameModel game : results) {
            model.addRow(new Object[]{
                game.getGameId(), game.getGameName(), game.getGenre(), game.getPrice(), game.getRating()
            });
        }
    
        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No games found.");
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int selectedRow = tblGames.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a game from the table first!");
            return;
        }
        
        int idToDelete = (int) tblGames.getValueAt(selectedRow, 0);
        
        // Always ask before deleting something forever!
        int response = JOptionPane.showConfirmDialog(this, "Delete this game?", "Confirm", JOptionPane.YES_NO_OPTION);
        
        if (response == JOptionPane.YES_OPTION) {
            controller.deleteGame(idToDelete);
            updateTable();
            JOptionPane.showMessageDialog(this, "Game deleted!");
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void tblGamesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGamesMouseClicked
        int row = tblGames.getSelectedRow();
        // Move the data from the table back into the text boxes for easy editing
        txtGameId.setText(tblGames.getValueAt(row, 0).toString());
        txtGameName.setText(tblGames.getValueAt(row, 1).toString());
        cmbGenre.setSelectedItem(tblGames.getValueAt(row, 2).toString());
        txtPrice.setText(tblGames.getValueAt(row, 3).toString());
        
        // Prevent changing the ID while editing
        txtGameId.setEditable(false);
    }//GEN-LAST:event_tblGamesMouseClicked

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        try {
            int id = Integer.parseInt(txtGameId.getText());
            String name = txtGameName.getText();
            String genre = cmbGenre.getSelectedItem().toString();
            double price = Double.parseDouble(txtPrice.getText());
            int rating = Integer.parseInt(cmbRating.getSelectedItem().toString());

            GameModel updatedGame = new GameModel(id, name, genre, price, rating);
            controller.updateGame(id, updatedGame);

            updateTable();
            txtGameId.setEditable(true);
            clearFields();
            JOptionPane.showMessageDialog(this, "Updated successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating data.");
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnClearSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearSearchActionPerformed
    txtSearch.setText(""); 
    updateTable();
    }//GEN-LAST:event_btnClearSearchActionPerformed

    private void cmbRatingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbRatingActionPerformed

    }//GEN-LAST:event_cmbRatingActionPerformed

    private void cmbSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbSortActionPerformed
        String selectedSort = cmbSort.getSelectedItem().toString();

        if (selectedSort.equals("Sort A-Z")) 
            controller.sortByName();
        else if (selectedSort.equals("Sort Z-A")) 
            controller.sortByNameDescending();
        else if (selectedSort.equals("Price: Low to High")) 
            controller.sortByPriceLowToHigh();
        else if (selectedSort.equals("Price: High to Low")) 
            controller.sortByPriceHighToLow();

        updateTable(); // Show the new order
    }//GEN-LAST:event_cmbSortActionPerformed
    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {                                         
        clearFields();
    }
    // Clears all text boxes so you can type something new
    private void clearFields() {
        txtGameId.setText("");
        txtGameName.setText("");
        txtPrice.setText("");
        cmbGenre.setSelectedIndex(0);
    }
    // Refreshes the table with the latest data from the Controller
    private void updateTable() {
        DefaultTableModel model = (DefaultTableModel) tblGames.getModel();
        model.setRowCount(0); // Start with a clean slate
        
        for (GameModel game : controller.getAllGames()) {
            model.addRow(new Object[]{
                game.getGameId(), game.getGameName(), game.getGenre(), game.getPrice(), game.getRating()
            });
        }
        // Update the counter on the Home screen
        lblTotalGames.setText("Total Games in Catalog: " + controller.getAllGames().size());
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClearSearch;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cmbGenre;
    private javax.swing.JComboBox<String> cmbRating;
    private javax.swing.JComboBox<String> cmbSort;
    private javax.swing.JEditorPane jEditorPane1;
    private javax.swing.JEditorPane jEditorPane2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTextPane jTextPane1;
    private javax.swing.JLabel lblTotalGames;
    private javax.swing.JPanel pnlHome;
    private javax.swing.JPanel pnlMain;
    private javax.swing.JPanel pnlManage;
    private javax.swing.JPanel pnlTools;
    private javax.swing.JPanel pnlView;
    private javax.swing.JTabbedPane tabPaneMain;
    private javax.swing.JTable tblGames;
    private javax.swing.JTextField txtGameId;
    private javax.swing.JTextField txtGameName;
    private javax.swing.JTextField txtPrice;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
// Main Method: This is the 'Start Button' for the whole project
    public static void main(String args[]) {
        // Sets the "Nimbus" look to make the app look like a modern computer program
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) { /* Handle errors */ }

        // Open the window
        java.awt.EventQueue.invokeLater(() -> new GameQuestView().setVisible(true));
    }

    // Helper method to switch from Login to Dashboard
    public void showMainDashboard() {
        java.awt.CardLayout cl = (java.awt.CardLayout) pnlMain.getLayout();
        cl.show(pnlMain, "dashboard"); 
    }  

    // These let the Brain (Controller) talk to the Login screen boxes
    public javax.swing.JButton getBtnLogin() { 
        return login.getBtnLogin(); }
    public javax.swing.JTextField getTxtUsername() { 
        return login.getTxtUsername(); }
    public javax.swing.JTextField getTxtPassword() { 
        return login.getTxtPassword(); }
}


