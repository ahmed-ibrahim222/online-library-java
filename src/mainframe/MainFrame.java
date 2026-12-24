/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mainframe;

import java.awt.Button;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import java.awt.Color;
import static java.lang.reflect.Array.set;
import javax.swing.JLabel;


public class MainFrame extends JFrame implements ActionListener {
     JButton B= new JButton("Book");
     JButton P= new JButton("Publisher");
     JButton A= new JButton("Author");
     
     
    public Object txtISBN;
    public Object txtTitle;
    public Object txtType;
    public Object txtPrice;
    public Object txtPageCount;
     
    
    
    
    public MainFrame(){
         setLayout(null);
         setVisible(true);
         setBounds(100,100,500,400);
         setTitle("E-Book System");
        
         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         
         B.setBounds(50, 200, 100, 50);
         B.addActionListener(this);
         add(B);
         
          P.setBounds(200, 200, 100, 50);
          P.addActionListener(this);
          add(P);
         
          A.setBounds(350, 200, 100, 50);
          A.addActionListener(this);
         add(A);
         
          //****************************color section*******************************/
         this.getContentPane().setBackground(Color.gray);
         
         B.setBackground(new Color(0, 102, 204)); 
         B.setForeground(Color.WHITE);             
         B.setFocusPainted(false);
         
         A.setBackground(new Color(0, 102, 204)); 
         A.setForeground(Color.WHITE);             
         A.setFocusPainted(false);
         
         P.setBackground(new Color(0, 102, 204)); 
         P.setForeground(Color.white);             
         P.setFocusPainted(false);
         
         
     }
     
    
    
    public static void main(String[] args) {
        MainFrame m= new MainFrame();
    }

  @Override
public void actionPerformed(ActionEvent e) {
    if (e.getSource() == B) {
       
        new Book(); 
        
        
       this.dispose(); 
       
    }
    
    else if (e.getSource() == A) {
        new Author();
        this.dispose();
    }
    
    else if (e.getSource() == P) {
        new publisher();
        this.dispose();
    }
}
    

}
