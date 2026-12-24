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
import javax.swing.*;

public class publisher extends JFrame implements ActionListener {
    
    JTextField txtpub_ID = new JTextField();
    JTextField txtName = new JTextField();
    JTextField txtCity = new JTextField();
    JTextField txtPhone = new JTextField();
    
    JButton btInsert = new JButton("Insert");
    JButton btUpdate = new JButton("Update"); 
    JButton btSearch = new JButton("Search");
    JButton btDelete = new JButton("Delete");
    JButton btBack   = new JButton("Back");

    public publisher() {
        setTitle("Publisher Management");
        setLayout(null);
        setBounds(200, 200, 450, 500);

        JLabel lb1 = new JLabel("Publisher ID:");
        lb1.setBounds(30, 40, 100, 30); add(lb1);
        txtpub_ID.setBounds(140, 40, 200, 30); add(txtpub_ID);

        JLabel lb2 = new JLabel("Name:");
        lb2.setBounds(30, 90, 100, 30); add(lb2);
        txtName.setBounds(140, 90, 200, 30); add(txtName);

        JLabel lb3 = new JLabel("City:"); 
        lb3.setBounds(30, 140, 100, 30); add(lb3);
        txtCity.setBounds(140, 140, 200, 30); add(txtCity);

        JLabel lb4 = new JLabel("Phone:"); 
        lb4.setBounds(30, 190, 100, 30); add(lb4);
        txtPhone.setBounds(140, 190, 200, 30); add(txtPhone);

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
                String sql = "INSERT INTO publisher (pub_ID, name, city, phone) VALUES (?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(txtpub_ID.getText()));
                pst.setString(2, txtName.getText());
                pst.setString(3, txtCity.getText());
                pst.setString(4, txtPhone.getText());
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Added successfully!");
            }
            
            else if (e.getSource() == btUpdate) {
                String sql = "UPDATE publisher SET name=?, city=?, phone=? WHERE pub_ID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, txtName.getText());
                pst.setString(2, txtCity.getText());
                pst.setString(3, txtPhone.getText());
                pst.setInt(4, Integer.parseInt(txtpub_ID.getText()));
                int row = pst.executeUpdate();
                if(row > 0) JOptionPane.showMessageDialog(this, "Edited successfully!");
                else JOptionPane.showMessageDialog(this, "ID not found!");
            }
            
            
            else if (e.getSource() == btDelete) {
                String sql = "DELETE FROM publisher WHERE pub_ID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(txtpub_ID.getText()));
                int row = pst.executeUpdate();
                if(row > 0) JOptionPane.showMessageDialog(this, "Deleted successfully!");
                else JOptionPane.showMessageDialog(this, "ID not found!");
            }
            
            else if (e.getSource() == btSearch) {
                String sql = "SELECT * FROM publisher WHERE pub_ID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(txtpub_ID.getText()));
                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    txtName.setText(rs.getString("name"));
                    txtCity.setText(rs.getString("city"));
                    txtPhone.setText(rs.getString("phone"));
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
            JOptionPane.showMessageDialog(this, "Erorr : " + ex.getMessage());
        }
    }
}

