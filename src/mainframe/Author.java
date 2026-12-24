/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mainframe;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JOptionPane;


public class Author extends JFrame implements ActionListener
{
    String L_Name, F_Name;
    int Aut_ID;
          
    JTextField txtAut_ID  = new JTextField();
    JTextField txtL_Name  = new JTextField();
    JTextField txtF_Name  = new JTextField();
    
    JButton btInsert = new JButton("Insert");
    JButton btUpdate = new JButton("Updata");
    JButton btSearch = new JButton("Search");
    JButton btDelete = new JButton("Delete");
    JButton btBack   = new JButton("Back");
    
    
    public Author(){
        
         setTitle("Author Managment");
         setLayout(null);
         setVisible(true);
         setBounds(200,200,450,500);
      
         JLabel lb1= new JLabel("Author_ID:");
         lb1.setBounds(30, 40, 100, 30);
         add(lb1);
         txtAut_ID.setBounds(140, 40, 200, 30);
         add(txtAut_ID);
         
         JLabel lb2= new JLabel("First Name:");
         lb2.setBounds(30, 90, 100, 30);
         add(lb2);
         txtF_Name.setBounds(140, 90, 200, 30);
         add(txtF_Name);
         
         JLabel lb3= new JLabel("List Name:");
         lb3.setBounds(30, 140, 200, 30);
         add(lb3);
         txtL_Name.setBounds(140, 140, 200, 30);
         add(txtL_Name);
         
         btInsert.setBounds(30, 300, 90, 40);
         add(btInsert);
         btUpdate.setBounds(130, 300, 90, 40);
         add(btUpdate);
         btSearch.setBounds(230, 300, 90, 40);
         add(btSearch);
         btDelete.setBounds(330, 300, 90, 40);
         add(btDelete);
         btBack.setBounds(180, 350, 90, 40);
         add(btBack);
        
         
         btInsert.addActionListener(this);
         btUpdate.addActionListener(this);
         btSearch.addActionListener(this);
         btDelete.addActionListener(this);
         btBack.addActionListener(this);

     //****************************color section*******************************/
         btInsert.setBackground(new Color(128, 128, 128)); 
         btInsert.setForeground(Color.WHITE);             
         btInsert.setFocusPainted(false);

        btUpdate.setBackground(new Color(128, 128, 128));
        btUpdate.setForeground(Color.WHITE);             
        btUpdate.setFocusPainted(false);
         
        btSearch.setBackground(new Color(128, 128, 128)); 
        btSearch.setForeground(Color.WHITE);             
        btSearch.setFocusPainted(false);
         
        btDelete.setBackground(new Color(128, 128, 128));
        btDelete.setForeground(Color.WHITE);             
        btDelete.setFocusPainted(false);
         
        btBack.setBackground(new Color(0, 102, 204)); 
        btBack.setForeground(Color.white);             
        btBack.setFocusPainted(false);
      
         
         this.getContentPane().setBackground(Color.lightGray);
         
         setVisible(true);
         
         
         
    }

   
  
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            Connection con = DBConnection.connect();
            
         
            if (e.getSource() == btInsert) {
                String sql = "INSERT INTO Author (Aut_ID, F_Name, L_Name) VALUES (?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(txtAut_ID.getText()));
                pst.setString(2, txtF_Name.getText());
                pst.setString(3, txtL_Name.getText());
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Added successfully!");
            }
            
           
            else if (e.getSource() == btUpdate) {
                String sql = "UPDATE Author SET F_Name=?, L_Name=? WHERE Aut_ID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, txtF_Name.getText());
                pst.setString(2, txtL_Name.getText());
                pst.setInt(3, Integer.parseInt(txtAut_ID.getText()));
                int row = pst.executeUpdate();
                if(row > 0) JOptionPane.showMessageDialog(this, "Edited successfully!");
                else JOptionPane.showMessageDialog(this, "ID not found !");
            }
            
            
            else if (e.getSource() == btDelete) {
                String sql = "DELETE FROM Author WHERE Aut_ID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(txtAut_ID.getText()));
                int row = pst.executeUpdate();
                if(row > 0) JOptionPane.showMessageDialog(this, "Deleted successfully!");
                else JOptionPane.showMessageDialog(this, "ID not found!");
            }
            
            
            else if (e.getSource() == btSearch) {
                String sql = "SELECT * FROM Author WHERE Aut_ID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(txtAut_ID.getText()));
                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    txtF_Name.setText(rs.getString("F_Name"));
                    txtL_Name.setText(rs.getString("L_Name"));
                } else {
                    JOptionPane.showMessageDialog(this, "No data found.");
                }
            }
            
             /////////////////////////////////
            else if (e.getSource() == btBack) {
             new MainFrame(); //Back دا بتاعه
             this.dispose(); 
             }
            //////////////////////////////////
            
            con.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, " Erorr: " + ex.getMessage());
        }
    
    
    
}
}
