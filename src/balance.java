import  java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import javax.swing.*;
public class balance extends JFrame implements ActionListener {

    Button cancel;
    String pin;
    public balance(String pin) {
        this.pin = pin;
        ImageIcon i = new ImageIcon(ClassLoader.getSystemResource("icons/Screenshot 2024-11-30 080923.png"));
        Image i2 = i.getImage().getScaledInstance(900, 1200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 850, 850);
        add(image);

        cancel = new Button("Back");
        cancel.setBounds(340, 400, 100, 40);
        image.add(cancel);
        cancel.addActionListener(this);

        conn c = new conn();
        int balance=0;
        try {
            ResultSet r = c.s.executeQuery("select * from bank where pin = '" + pin + "' ");
            while (r.next()) {
                if (r.getString("type").equals("Deposit")) {
                    balance = balance + Integer.parseInt(r.getString("amount"));
                } else {
                    balance = balance - Integer.parseInt(r.getString("amount"));
                }
            }

        }catch (Exception en){
            System.out.println(en.getMessage());
        }


        JLabel l = new JLabel("Your balance is Rs :"+balance);
        l.setBounds(175, 220, 300, 35);
        l.setFont(new Font("Raleway", Font.BOLD, 20));
        l.setForeground(Color.BLACK);
        image.add(l);

        setSize(850, 850);
        setVisible(true);
        setLocation(300, 0);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==cancel){
            setVisible(false);
            new Atm(pin).setVisible(true);
        }

    }

    public static void main(String [] args){
        new balance("");
    }


}
