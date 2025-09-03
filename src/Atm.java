import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
public class Atm extends JFrame implements ActionListener {

    Button cash,deposit,statement,cancel,fast_cash,pin_change,balance;
    String pin;
    public Atm( String pin){
        this.pin=pin;
        setLayout(null);
        ImageIcon logo=new ImageIcon(ClassLoader.getSystemResource("icons/Screenshot 2024-11-30 080923.png"));
        Image i= logo.getImage().getScaledInstance(900,1200, Image.SCALE_DEFAULT);
        ImageIcon i2=new ImageIcon(i);
        JLabel image=new JLabel(i2);
        image.setBounds(0,0,850,850);
        add(image);

        JLabel l=new JLabel("Pleasse select your  transaction");
        l.setBounds(190,175,400,35);
        l.setForeground(Color.black);
        image.add(l);
        l.setFont(new Font("Raleway", Font.BOLD, 18));

        cash=new Button("Cash Withrawl");
        cash.setBounds(185,233,120,46);
        cash.setBackground(Color.LIGHT_GRAY);
        cash.setForeground(Color.BLACK);
        image.add(cash);
        cash.addActionListener(this);

        deposit=new Button("Deposit");
        deposit.setBounds(345,233,120,46);
        deposit.setBackground(Color.LIGHT_GRAY);
        deposit.setForeground(Color.black);
        image.add(deposit);
        deposit.addActionListener(this);

        statement=new Button(" Statement");
        statement.setBounds(185,298,120,46);
        statement.setBackground(Color.LIGHT_GRAY);
        statement.setForeground(Color.BLACK);
        image.add(statement);
        statement.addActionListener(this);

        fast_cash=new Button("Fast Cash");
        fast_cash.setBounds(345,298,120,46);
        fast_cash.setBackground(Color.LIGHT_GRAY);
        fast_cash.setForeground(Color.BLACK);
        image.add(fast_cash);
        fast_cash.addActionListener(this);

        pin_change=new Button("Pin Change");
        pin_change.setBounds(185,363,120,46);
        pin_change.setBackground(Color.LIGHT_GRAY);
        pin_change.setForeground(Color.BLACK);
        image.add(pin_change);
        pin_change.addActionListener(this);

        balance=new Button("Balance Inquery");
        balance.setBounds(345,363,120,46);
        image.add(balance);
        balance.setBackground(Color.LIGHT_GRAY);
        balance.setForeground(Color.BLACK);
        balance.addActionListener(this);

        cancel=new Button("Exit");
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
            System.exit(0);
        }else if(e.getSource()==deposit){
            setVisible(false);
            new Deposit(pin).setVisible(true);
        }
        else if(e.getSource()==cash){
            setVisible(false);
            new withdraw(pin).setVisible(true);

        } else if (e.getSource()==pin_change) {
            setVisible(false);
            new pin_change(pin).setVisible(true);

        }  else if(e.getSource()==fast_cash)
        {
            setVisible(false);
            new fast_cash(pin).setVisible(true);
        } else if (e.getSource()==balance) {
            setVisible(false);
            new balance(pin).setVisible(true);
        }else if(e.getSource()==statement){
            new statement(pin).setVisible(true);
        }
    }

    public static void main(String [] args){
        new Atm("");
    }


}
