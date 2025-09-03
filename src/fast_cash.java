import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.*;
import java.util.Date;

public class fast_cash extends JFrame implements ActionListener {

    JButton cash,deposit,statement,cancel,fast_cash,pin_change,balance;
    String pin;
    public fast_cash( String pin){
        this.pin=pin;
        setLayout(null);
        ImageIcon logo=new ImageIcon(ClassLoader.getSystemResource("icons/Screenshot 2024-11-30 080923.png"));
        Image i= logo.getImage().getScaledInstance(900,1200, Image.SCALE_DEFAULT);
        ImageIcon i2=new ImageIcon(i);
        JLabel image=new JLabel(i2);
        image.setBounds(0,0,850,850);
        add(image);

        JLabel l=new JLabel("Pleasse select your  Amount");
        l.setBounds(190,175,400,35);
        l.setForeground(Color.black);
        image.add(l);
        l.setFont(new Font("Raleway", Font.BOLD, 18));

        cash=new JButton("500 ");
        cash.setBounds(185,233,120,46);
        cash.setBackground(Color.LIGHT_GRAY);
        cash.setForeground(Color.BLACK);
        image.add(cash);
        cash.addActionListener(this);

        deposit=new JButton("1000");
        deposit.setBounds(345,233,120,46);
        deposit.setBackground(Color.LIGHT_GRAY);
        deposit.setForeground(Color.black);
        image.add(deposit);
        deposit.addActionListener(this);

        statement=new JButton(" 2000");
        statement.setBounds(185,298,120,46);
        statement.setBackground(Color.LIGHT_GRAY);
        statement.setForeground(Color.BLACK);
        image.add(statement);
        statement.addActionListener(this);

        fast_cash=new JButton(" 3000");
        fast_cash.setBounds(345,298,120,46);
        fast_cash.setBackground(Color.LIGHT_GRAY);
        fast_cash.setForeground(Color.BLACK);
        image.add(fast_cash);
        fast_cash.addActionListener(this);

        pin_change=new JButton("5000");
        pin_change.setBounds(185,363,120,46);
        pin_change.setBackground(Color.LIGHT_GRAY);
        pin_change.setForeground(Color.BLACK);
        image.add(pin_change);
        pin_change.addActionListener(this);

        balance=new JButton("10000");
        balance.setBounds(345,363,120,46);
        image.add(balance);
        balance.setBackground(Color.LIGHT_GRAY);
        balance.setForeground(Color.BLACK);
        balance.addActionListener(this);

        cancel=new JButton("Back");
        cancel.setBounds(345,428,120,46);
        image.add(cancel);
        cancel.setBackground(Color.RED);
        cancel.setForeground(Color.BLACK);
        cancel.addActionListener(this);


        setSize(850,850);
        setVisible(true);
        setLocation(300,0);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cancel){
            setVisible(true);
            new Atm(pin).setVisible(true);
        }else {

            String amount=((JButton)e.getSource()).getText().trim();
            conn c=new conn();
            try{
                ResultSet r=c.s.executeQuery("select * from bank where pin = '"+pin+"' ");
                int balance=0;
                while(r.next()){
                    if(r.getString("type").equals("Deposit")){
                        balance =balance+Integer.parseInt(r.getString("amount"));
                    }else{
                        balance = balance-Integer.parseInt(r.getString("amount"));
                    }

                 if(e.getSource()!= cancel && balance < Integer.parseInt(amount)){
                     JOptionPane.showMessageDialog(null,"insufficient balance");
                     return;
                 }
                    Date date=new Date();
                 String query="insert into bank values('"+pin+"','"+date+"','withdraw','"+amount+"')";
                 c.s.executeUpdate(query);
                 JOptionPane.showMessageDialog(null,"Rs"+amount+"debited  success");
                 setVisible(false);
                 new Atm(pin).setVisible(true);
                }

            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }

        }


    }

    public static void main(String [] args){
        new fast_cash("");
    }


}

