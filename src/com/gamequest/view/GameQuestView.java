package com.gamequest.view;

import com.gamequest.controller.GameController;
import com.gamequest.model.GameModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class GameQuestView extends javax.swing.JFrame {

    // This is the "Wire" that connects the screen to the Brain (Controller)
    private final GameController controller;

    /**
     * Constructor: This runs the second the app opens.
     */
    public GameQuestView() {
        // Wake up the Brain
        controller = new GameController();
        
        // Build all the buttons and boxes on the screen
        initComponents();
    }
    // --- BUTTON ACTIONS ---
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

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
        pnlView = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblGames = new javax.swing.JTable();
        pnlTools = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnSort = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();

        jScrollPane2.setViewportView(jEditorPane1);

        jScrollPane3.setViewportView(jEditorPane2);

        jScrollPane4.setViewportView(jTextPane1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("GameQuest - Your Ultimate Game Store");
        setMinimumSize(new java.awt.Dimension(1000, 700));
        setResizable(false);

        pnlMain.setBackground(new java.awt.Color(102, 255, 255));
        pnlMain.setForeground(new java.awt.Color(255, 255, 255));

        pnlHome.setBackground(new java.awt.Color(32, 56, 84));

        jLabel6.setFont(new java.awt.Font("Verdana", 0, 36)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 255, 255));
        jLabel6.setText("GAMEQUEST INVENTORY SYSTEM");

        lblTotalGames.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblTotalGames.setForeground(new java.awt.Color(0, 255, 255));
        lblTotalGames.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTotalGames.setText("Total Games in Catalog: 0");

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/gamequest/view/250x250.png"))); // NOI18N

        jLabel8.setBackground(new java.awt.Color(102, 255, 255));
        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 255, 255));
        jLabel8.setText("Manage your stock, update prices, and organize your collection with ease.");

        javax.swing.GroupLayout pnlHomeLayout = new javax.swing.GroupLayout(pnlHome);
        pnlHome.setLayout(pnlHomeLayout);
        pnlHomeLayout.setHorizontalGroup(
            pnlHomeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHomeLayout.createSequentialGroup()
                .addGroup(pnlHomeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlHomeLayout.createSequentialGroup()
                        .addGap(245, 245, 245)
                        .addComponent(jLabel8))
                    .addGroup(pnlHomeLayout.createSequentialGroup()
                        .addGap(346, 346, 346)
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlHomeLayout.createSequentialGroup()
                        .addGap(331, 331, 331)
                        .addComponent(lblTotalGames))
                    .addGroup(pnlHomeLayout.createSequentialGroup()
                        .addGap(154, 154, 154)
                        .addComponent(jLabel6)))
                .addContainerGap(172, Short.MAX_VALUE))
        );
        pnlHomeLayout.setVerticalGroup(
            pnlHomeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHomeLayout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addGap(71, 71, 71)
                .addComponent(lblTotalGames)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel10)
                .addContainerGap(73, Short.MAX_VALUE))
        );

        tabPaneMain.addTab("Home", pnlHome);

        pnlManage.setBackground(new java.awt.Color(33, 37, 41));
        pnlManage.setForeground(new java.awt.Color(255, 255, 255));
        pnlManage.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        pnlManage.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(0, 255, 255));
        jLabel1.setForeground(new java.awt.Color(0, 255, 255));
        jLabel1.setText("Game ID :");
        pnlManage.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 130, -1, -1));

        txtGameId.setText("jTextField1");
        pnlManage.add(txtGameId, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 120, 390, -1));

        jLabel3.setBackground(new java.awt.Color(0, 255, 255));
        jLabel3.setForeground(new java.awt.Color(0, 255, 255));
        jLabel3.setText("Game Name:");
        pnlManage.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 180, -1, -1));

        txtGameName.setText("jTextField1");
        txtGameName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtGameNameActionPerformed(evt);
            }
        });
        pnlManage.add(txtGameName, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 170, 390, -1));

        jLabel2.setBackground(new java.awt.Color(0, 255, 255));
        jLabel2.setForeground(new java.awt.Color(0, 255, 255));
        jLabel2.setText("Genre:");
        pnlManage.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 220, -1, -1));

        cmbGenre.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Action", "Adventure", "RPG", "Simulation", "Sports", "Stratergy" }));
        pnlManage.add(cmbGenre, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 220, 390, -1));

        jLabel4.setBackground(new java.awt.Color(0, 255, 255));
        jLabel4.setForeground(new java.awt.Color(0, 255, 255));
        jLabel4.setText("Price ($):");
        pnlManage.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 270, -1, -1));

        txtPrice.setText("jTextField1");
        pnlManage.add(txtPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 270, 390, -1));

        btnAdd.setBackground(new java.awt.Color(102, 255, 102));
        btnAdd.setText("Add Game");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        pnlManage.add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 340, 390, -1));

        btnDelete.setBackground(new java.awt.Color(255, 51, 51));
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("Delete Game");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });
        pnlManage.add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 420, 250, -1));

        btnUpdate.setBackground(new java.awt.Color(51, 255, 51));
        btnUpdate.setText("Update Game");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });
        pnlManage.add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 380, 330, -1));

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

        txtSearch.setText("txtSearch");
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

        btnSort.setText("Sort by Price");
        btnSort.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSortActionPerformed(evt);
            }
        });
        pnlTools.add(btnSort);

        javax.swing.GroupLayout pnlViewLayout = new javax.swing.GroupLayout(pnlView);
        pnlView.setLayout(pnlViewLayout);
        pnlViewLayout.setHorizontalGroup(
            pnlViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 943, Short.MAX_VALUE)
            .addComponent(pnlTools, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlViewLayout.setVerticalGroup(
            pnlViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlViewLayout.createSequentialGroup()
                .addComponent(pnlTools, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 513, Short.MAX_VALUE))
        );

        tabPaneMain.addTab("View Inventory", pnlView);

        jLabel9.setFont(new java.awt.Font("Verdana", 0, 36)); // NOI18N
        jLabel9.setText("WELCOME!!!");

        javax.swing.GroupLayout pnlMainLayout = new javax.swing.GroupLayout(pnlMain);
        pnlMain.setLayout(pnlMainLayout);
        pnlMainLayout.setHorizontalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabPaneMain)
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addGap(339, 339, 339)
                .addComponent(jLabel9)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlMainLayout.setVerticalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlMainLayout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tabPaneMain, javax.swing.GroupLayout.PREFERRED_SIZE, 589, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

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
        // Read what the user typed in the boxes
        int id = Integer.parseInt(txtGameId.getText());
        String name = txtGameName.getText();
        String genre = cmbGenre.getSelectedItem().toString();
        double price = Double.parseDouble(txtPrice.getText());

        // Rule: You can't have a game that costs less than zero!
        if (price < 0) {
            JOptionPane.showMessageDialog(this, "Price cannot be negative!");
            return;
        }

        // Put the info into a "Game" package and send it to the Brain
        GameModel newGame = new GameModel(id, name, genre, price);
        controller.addGame(newGame);

        // Show a happy message and refresh the list
        JOptionPane.showMessageDialog(this, name + " added to inventory!");
        updateTable();
        clearFields(); // Empty the boxes for the next game

    } catch (NumberFormatException e) {
        // If the user typed letters instead of numbers, show an error
        JOptionPane.showMessageDialog(this, "Please enter numbers for ID and Price!");
    }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        String searchText = txtSearch.getText().trim();
    
    // If the search box is empty, just show the whole list
    if (searchText.isEmpty()) {
        updateTable();
        return;
    }
    
    // Ask the Brain to find games with that name
    List<GameModel> results = controller.searchGames(searchText);
    
    // Clear the table and show only the games the Brain found
    DefaultTableModel model = (DefaultTableModel) tblGames.getModel();
    model.setRowCount(0);
    
    for (GameModel game : results) {
        model.addRow(new Object[]{
            game.getGameId(), 
            game.getGameName(), 
            game.getGenre(), 
            game.getPrice(),
            "Not Rated"
        });
    }
    
    // If the Brain found nothing, tell the user
    if (results.isEmpty()) {
        JOptionPane.showMessageDialog(this, "No games found with that name.");
    }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
    // Check which row the user clicked on
    int selectedRow = tblGames.getSelectedRow();
    
    // If they didn't click any row, tell them to pick one first
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a game from the table first!");
        return;
    }
    
    // Get the ID of the game from the first column
    int idToDelete = (int) tblGames.getValueAt(selectedRow, 0);
    
    // Ask "Are you sure?" before throwing it away
    int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this game?", "Confirm", JOptionPane.YES_NO_OPTION);
    
    if (response == JOptionPane.YES_OPTION) {
        controller.deleteGame(idToDelete); // Tell Brain to remove it
        updateTable(); // Refresh the screen
        JOptionPane.showMessageDialog(this, "Game deleted successfully!");
    }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSortActionPerformed
        controller.sortByPrice(); // 1. Tell the Brain to line up games from cheapest to most expensive
        updateTable(); // 2. Refresh the screen to show the new order
        JOptionPane.showMessageDialog(this, "Games sorted by price (Low to High)!");
    }//GEN-LAST:event_btnSortActionPerformed

    private void tblGamesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGamesMouseClicked
    // When a user clicks a row, the info "jumps" back into the text boxes
        int row = tblGames.getSelectedRow();
    txtGameId.setText(tblGames.getValueAt(row, 0).toString());
    txtGameName.setText(tblGames.getValueAt(row, 1).toString());
    cmbGenre.setSelectedItem(tblGames.getValueAt(row, 2).toString());
    txtPrice.setText(tblGames.getValueAt(row, 3).toString());
    
    // Lock the ID box so they don't change the game's "Social Security Number"
    txtGameId.setEditable(false);
    }//GEN-LAST:event_tblGamesMouseClicked

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        try {
            // Get the new info from the boxes
        int id = Integer.parseInt(txtGameId.getText());
        String name = txtGameName.getText();
        String genre = cmbGenre.getSelectedItem().toString();
        double price = Double.parseDouble(txtPrice.getText());

        // Create the "New and Improved" version of the game
        GameModel updatedGame = new GameModel(id, name, genre, price);

        // Tell the Brain to swap the old game for this new one
        controller.updateGame(id, updatedGame);

        // Refresh the list and unlock the ID box
        updateTable();
        txtGameId.setEditable(true);
        clearFields();
        JOptionPane.showMessageDialog(this, "Game updated successfully!");

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Please enter valid data!");
    }
    }//GEN-LAST:event_btnUpdateActionPerformed
    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {                                         
        clearFields();
    }
    private void clearFields() {
    txtGameId.setText("");
    txtGameName.setText("");
    txtPrice.setText("");
    cmbGenre.setSelectedIndex(0);
}
    private void updateTable() {
        // This gets the "Paper" for our table
        DefaultTableModel model = (DefaultTableModel) tblGames.getModel();
        
        // Clear the table so we don't show duplicates
        model.setRowCount(0);
        
        // Ask the Brain for all games and draw them on the table row by row
        for (GameModel game : controller.getAllGames()) {
            model.addRow(new Object[]{
                game.getGameId(), 
                game.getGameName(), 
                game.getGenre(), 
                game.getPrice(),
                "Not Rated" // We can add ratings later!
            });
        }
        // This tells the label to show the size of the list from the Brain (Controller)
    lblTotalGames.setText("Total Games in Catalog: " + controller.getAllGames().size());
    }
    
   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnSort;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cmbGenre;
    private javax.swing.JEditorPane jEditorPane1;
    private javax.swing.JEditorPane jEditorPane2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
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
public static void main(String args[]) {
        
        // This makes the app look pretty and modern
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(GameQuestView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GameQuestView().setVisible(true);
            }
        });
    }
}
