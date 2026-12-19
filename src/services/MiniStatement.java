package services;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

import Conne.Conn;


public class MiniStatement extends JFrame{
    String pinnumber;

    public MiniStatement(String pinnumber){

        setLayout(null);
        JLabel mini = new JLabel();
        mini.setBounds(20, 140, 400, 200);
        add(mini);

        JLabel bank = new JLabel("State Bank Of India");
        bank.setBounds(150, 20, 150, 20);
        add(bank);

        JLabel card = new JLabel();
        card.setBounds(20, 80, 300, 20);
        add(card);

        JLabel balance = new JLabel();
        balance.setBounds(20, 400, 300, 20);
        add(balance);

        try{
           Conn conn = new Conn();
           ResultSet rs = conn.s.executeQuery("Select * from login where pin = '"+pinnumber+"'");
           while(rs.next()){
            card.setText("Card Number: " + rs.getString("cardNumber").substring(0, 4) + "XXXXXXXX" + rs.getString("cardNumber").substring(12));
           }


        }
        catch(Exception e){
            System.out.println(e);
        }

        try{
            Conn conn = new Conn();
            int bal = 0;
            ResultSet rs = conn.s.executeQuery("SELECT * FROM Bank where pin = '"+pinnumber+"'");
            while(rs.next()){
                mini.setText(mini.getText() + "<html>" + rs.getString("date") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + 
                rs.getString("transactionType") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" +  rs.getString("amount") + "<br><br><html>");
                    
                if(rs.getString("transactionType").equals("Deposit")){
                    bal += Integer.parseInt(rs.getString("amount"));
                }
                else{
                    bal -= Integer.parseInt(rs.getString("amount"));
                }
            }
            balance.setText("Your Current account balance is Rs:  " + bal);
           
                

        }
        catch(Exception e){
            System.out.println(e);
        }


        setSize(400, 600);
        setLocation(20, 20);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);

    }
    
    








    public static void main(String[] args) {
        
        new MiniStatement("");
    }
}

