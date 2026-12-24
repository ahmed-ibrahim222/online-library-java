/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mainframe;

import java.awt.Color;
import java.awt.Font;
import static java.awt.PageAttributes.MediaType.B;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;

public class Book extends JFrame implements ActionListener {
    
    int ISBN,pub_ID, price;
    String title, type, page_conut;
    
    JTextField txtISBN = new JTextField();
    JTextField txtTitle = new JTextField();
    JTextField txtType = new JTextField();
    JTextField txtPrice = new JTextField();
    JTextField txtPageCount = new JTextField();
    JTextField txtpub_ID = new JTextField();
    
    
    JButton btInsert = new JButton("Insert");
    JButton btUpdate = new JButton("Update"); 
    JButton btSearch = new JButton("Search");
    JButton btDelete = new JButton("Delete");
    JButton btBack   = new JButton("Back");
    

    public Book() {
        setTitle("Book Management");
        setLayout(null);
        setBounds(150, 150, 450, 550);

        JLabel lb1 = new JLabel("ISBN:"); 
        lb1.setBounds(30, 40, 100, 30); add(lb1);
        txtISBN.setBounds(140, 40, 200, 30);
        add(txtISBN);
        
        JLabel lb2 = new JLabel("Title:");
        lb2.setBounds(30, 90, 100, 30); add(lb2);
        txtTitle.setBounds(140, 90, 200, 30);
        add(txtTitle);

        JLabel lb3 = new JLabel("Type:");
        lb3.setBounds(30, 140, 200, 30); add(lb3);
        txtType.setBounds(140, 140, 200, 30); 
        add(txtType);

        JLabel lb4 = new JLabel("Price:");
        lb4.setBounds(30, 190, 100, 30); add(lb4);
        txtPrice.setBounds(140, 190, 200, 30);
        add(txtPrice);

        JLabel lb5 = new JLabel("Page Count:");
        lb5.setBounds(30, 240, 100, 30); add(lb5);
        txtPageCount.setBounds(140, 240, 200, 30);
        add(txtPageCount);

        JLabel lb6 = new JLabel("Publisher ID:");
        lb6.setBounds(30, 290, 100, 30); add(lb6);
        txtpub_ID.setBounds(140, 290, 200, 30);
        add(txtpub_ID);

        
        btInsert.setBounds(30, 350, 90, 40); 
        add(btInsert);
        btUpdate.setBounds(130, 350, 90, 40);
        add(btUpdate);
        btSearch.setBounds(230, 350, 90, 40); 
        add(btSearch);
        btDelete.setBounds(330, 350, 90, 40);
        add(btDelete);
        btBack.setBounds(170, 420, 90, 40); 
        add(btBack);
        

        btInsert.addActionListener(this);
        btUpdate.addActionListener(this);
        btSearch.addActionListener(this);
        btDelete.addActionListener(this);
        btBack.addActionListener  (this);
        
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
                
                String sql = "INSERT INTO Book (ISBN, price, title, type, page_conut, pub_ID) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(txtISBN.getText()));
                pst.setInt(2, Integer.parseInt(txtPrice.getText()));
                pst.setString(3, txtTitle.getText());
                pst.setString(4, txtType.getText());
                pst.setInt(5, Integer.parseInt(txtPageCount.getText()));
                pst.setInt(6, Integer.parseInt(txtpub_ID.getText()));
                
                
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Added successfully!");
            }
            /////////////////////////////////
            else if (e.getSource() == btBack) {
             new MainFrame(); //Back دا بتاعه
             this.dispose(); 
             }
            //////////////////////////////////
         
            
            else if (e.getSource() == btUpdate) {
                String sql = "UPDATE Book SET price=?, title=?, type=?, page_conut=?, pub_ID=?  WHERE ISBN=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(txtPrice.getText()));
                pst.setString(2, txtTitle.getText());
                pst.setString(3, txtType.getText());
                pst.setInt(4, Integer.parseInt(txtPageCount.getText()));
                pst.setInt(5, Integer.parseInt(txtpub_ID.getText()));
                pst.setInt(6, Integer.parseInt(txtISBN.getText()));
                int row = pst.executeUpdate();
                if(row > 0) JOptionPane.showMessageDialog(this, "Edited successfully!");
                else JOptionPane.showMessageDialog(this, "ISBN not found!");
            }
            
            
            else if (e.getSource() == btDelete) {
                String sql = "DELETE FROM Book WHERE ISBN=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(txtISBN.getText()));
                int row = pst.executeUpdate();
                if(row > 0) JOptionPane.showMessageDialog(this, "Deleted successfully!");
                else JOptionPane.showMessageDialog(this, "ID not found!");
            }
            
          
            else if (e.getSource() == btSearch) {
                String sql = "SELECT * FROM Book WHERE ISBN=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(txtISBN.getText()));
                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    txtPrice.setText(rs.getString("price"));
                    txtTitle.setText(rs.getString("title"));
                    txtType.setText(rs.getString("type"));
                    txtPageCount.setText(rs.getString("page_conut"));
                    txtpub_ID.setText(rs.getString("pub_ID"));

                    
                    
                } else {
                    JOptionPane.showMessageDialog(this, "No data found.");
                }
            }
            
            con.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erorr: " + ex.getMessage());
        }
        
        
        
    }
}
