package com.gamequest.view;

import com.gamequest.controller.GameController;
import com.gamequest.model.GameModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class GameQuestView extends javax.swing.JFrame {

    // This is the "Nerve" that connects the View to the Brain (Controller)
    private final GameController controller;

    /**
     * Constructor: This runs the second the app opens.
     */
    public GameQuestView() {
        // 1. Wake up the Brain
        controller = new GameController();
        
        // 2. Build the screen (NetBeans-generated method)
        initComponents();
    }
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

        jScrollPane2.setViewportView(jEditorPane1);

        jScrollPane3.setViewportView(jEditorPane2);

        jScrollPane4.setViewportView(jTextPane1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("GameQuest - Your Ultimate Game Store");
        setMinimumSize(new java.awt.Dimension(1000, 700));
        setPreferredSize(new java.awt.Dimension(1000, 700));
        setResizable(false);

        pnlMain.setBackground(new java.awt.Color(33, 37, 41));
        pnlMain.setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout pnlHomeLayout = new javax.swing.GroupLayout(pnlHome);
        pnlHome.setLayout(pnlHomeLayout);
        pnlHomeLayout.setHorizontalGroup(
            pnlHomeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 817, Short.MAX_VALUE)
        );
        pnlHomeLayout.setVerticalGroup(
            pnlHomeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 291, Short.MAX_VALUE)
        );

        tabPaneMain.addTab("Home", pnlHome);

        pnlManage.setBackground(new java.awt.Color(33, 37, 41));
        pnlManage.setForeground(new java.awt.Color(255, 255, 255));
        pnlManage.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        pnlManage.setLayout(new java.awt.GridBagLayout());

        jLabel1.setBackground(new java.awt.Color(0, 255, 255));
        jLabel1.setForeground(new java.awt.Color(0, 255, 255));
        jLabel1.setText("Game ID :");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnlManage.add(jLabel1, gridBagConstraints);

        txtGameId.setText("jTextField1");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnlManage.add(txtGameId, gridBagConstraints);

        jLabel3.setBackground(new java.awt.Color(0, 255, 255));
        jLabel3.setForeground(new java.awt.Color(0, 255, 255));
        jLabel3.setText("Game Name:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnlManage.add(jLabel3, gridBagConstraints);

        txtGameName.setText("jTextField1");
        txtGameName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtGameNameActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnlManage.add(txtGameName, gridBagConstraints);

        jLabel2.setBackground(new java.awt.Color(0, 255, 255));
        jLabel2.setForeground(new java.awt.Color(0, 255, 255));
        jLabel2.setText("Genre:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnlManage.add(jLabel2, gridBagConstraints);

        cmbGenre.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnlManage.add(cmbGenre, gridBagConstraints);

        jLabel4.setBackground(new java.awt.Color(0, 255, 255));
        jLabel4.setForeground(new java.awt.Color(0, 255, 255));
        jLabel4.setText("Price ($):");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnlManage.add(jLabel4, gridBagConstraints);

        txtPrice.setText("jTextField1");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnlManage.add(txtPrice, gridBagConstraints);

        btnAdd.setBackground(new java.awt.Color(40, 167, 69));
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setText("Add Game");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnlManage.add(btnAdd, gridBagConstraints);

        btnDelete.setBackground(new java.awt.Color(255, 51, 51));
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("Delete Game");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 7;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnlManage.add(btnDelete, gridBagConstraints);

        btnUpdate.setBackground(new java.awt.Color(40, 167, 69));
        btnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdate.setText("Update Game");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 8;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        pnlManage.add(btnUpdate, gridBagConstraints);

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
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 817, Short.MAX_VALUE)
            .addComponent(pnlTools, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlViewLayout.setVerticalGroup(
            pnlViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlViewLayout.createSequentialGroup()
                .addComponent(pnlTools, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE))
        );

        tabPaneMain.addTab("View Inventory", pnlView);

        javax.swing.GroupLayout pnlMainLayout = new javax.swing.GroupLayout(pnlMain);
        pnlMain.setLayout(pnlMainLayout);
        pnlMainLayout.setHorizontalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlMainLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabPaneMain)
                .addContainerGap())
        );
        pnlMainLayout.setVerticalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlMainLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(tabPaneMain, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        // Step A: Get the text from boxes
        int id = Integer.parseInt(txtGameId.getText());
        String name = txtGameName.getText();
        String genre = cmbGenre.getSelectedItem().toString();
        double price = Double.parseDouble(txtPrice.getText());

        // Step B: Math Rule (No negative money!)
        if (price < 0) {
            JOptionPane.showMessageDialog(this, "Price cannot be negative!");
            return;
        }

        // Step C: Package it and send to the Brain (Controller)
        GameModel newGame = new GameModel(id, name, genre, price);
        controller.addGame(newGame);

        // Step D: Tell the user it worked
        JOptionPane.showMessageDialog(this, name + " added to inventory!");
        updateTable();
        clearFields(); // This clears the boxes

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Please enter numbers for ID and Price!");
    }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        String searchText = txtSearch.getText().trim();
    
    // 1. If the search box is empty, just show everything again
    if (searchText.isEmpty()) {
        updateTable();
        return;
    }
    
    // 2. Ask the brain to find the matching games
    List<GameModel> results = controller.searchGames(searchText);
    
    // 3. Clear the table and show ONLY the results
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
    
    // 4. If nothing was found, tell the user
    if (results.isEmpty()) {
        JOptionPane.showMessageDialog(this, "No games found with that name.");
    }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // 1. Ask the Table: "Which row did the user click?"
    int selectedRow = tblGames.getSelectedRow();
    
    // 2. Safety Check: If they didn't click anything, tell them!
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a game from the table first!");
        return;
    }
    
    // 3. Get the ID from the first column (Column 0) of the selected row
    int idToDelete = (int) tblGames.getValueAt(selectedRow, 0);
    
    // 4. Confirm with the user (Good "Human-Computer Interaction" practice)
    int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this game?", "Confirm", JOptionPane.YES_NO_OPTION);
    
    if (response == JOptionPane.YES_OPTION) {
        // 5. Tell the Brain to remove it
        controller.deleteGame(idToDelete);
        
        // 6. Refresh the table so it disappears
        updateTable();
        JOptionPane.showMessageDialog(this, "Game deleted successfully!");
    }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSortActionPerformed
        // 1. Tell the Brain to sort the list (Cheapest to Most Expensive)
        controller.sortByPrice();
    
    // 2. Refresh the table so the user sees the new order
        updateTable();
    
    // 3. Feedback for the user
        JOptionPane.showMessageDialog(this, "Games sorted by price (Low to High)!");
    }//GEN-LAST:event_btnSortActionPerformed

    private void tblGamesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGamesMouseClicked
        int row = tblGames.getSelectedRow();
    // When you click a row, the info "jumps" into the text boxes!
    txtGameId.setText(tblGames.getValueAt(row, 0).toString());
    txtGameName.setText(tblGames.getValueAt(row, 1).toString());
    cmbGenre.setSelectedItem(tblGames.getValueAt(row, 2).toString());
    txtPrice.setText(tblGames.getValueAt(row, 3).toString());
    
    // We lock the ID box because you shouldn't change the "Student ID" of a game!
    txtGameId.setEditable(false);
    }//GEN-LAST:event_tblGamesMouseClicked

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        try {
        int id = Integer.parseInt(txtGameId.getText());
        String name = txtGameName.getText();
        String genre = cmbGenre.getSelectedItem().toString();
        double price = Double.parseDouble(txtPrice.getText());

        // 1. Create the new version of the game
        GameModel updatedGame = new GameModel(id, name, genre, price);

        // 2. Tell the Brain to replace the old one
        controller.updateGame(id, updatedGame);

        // 3. Refresh and unlock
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
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTextPane jTextPane1;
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
        /* Set the Nimbus look and feel */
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
