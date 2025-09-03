import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.sql.*;
public class Login extends JFrame implements ActionListener {

    Label card_no,pin;
    Button login,clear,sign_up;
    TextField card_text,pin_text;

    public Login(){
        setLayout(null);
        ImageIcon logo=new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image i= logo.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon i2=new ImageIcon(i);
        JLabel l=new JLabel(i2);
        l.setBounds(50,10,100,80);
        add(l);

        JLabel l1=new JLabel(" WELCOME TO ATM");
        l1.setFont(new Font("Osward",Font.BOLD,40));
        l1.setBounds(180,25,500,50);
        add(l1);

        card_no=new Label(" CARD NO:");
        card_no.setBounds(80,180,160,50);
        card_no.setFont(new Font("Osward",Font.BOLD,30));
        add(card_no);

        card_text=new TextField(20);
        card_text.setBounds(300,180,300,40);
        card_text.setFont(new Font("Osward",Font.BOLD,22));
        add(card_text);

        pin=new Label("PIN:");
        pin.setBounds(90,280,100,50);
        pin.setFont(new Font("osward",Font.BOLD,30));
        add(pin);

        pin_text=new TextField(20);
        pin_text.setBounds(300,280,300,40);
        pin_text.setFont(new Font("Osward",Font.BOLD,22));
        add(pin_text);

        login=new Button("LOGIN");
        login.setBounds(480,380,120,70);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.white);
        add(login);
        login.addActionListener(this);

        clear=new Button("CLEAR");
        clear.setBounds(300,380,120,70);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.white);
        add(clear);
        clear.addActionListener(this);

        sign_up=new Button("SIGN UP");
        sign_up.setBounds(300,480,300,60);
        sign_up.setBackground(Color.BLACK);
        sign_up.setForeground(Color.white);
        add(sign_up);
        sign_up.addActionListener( this);

        setVisible(true);
        setSize(800,650);
        setLocation(350,100);
        setTitle(" LOGIN PAGE OF THE ATM");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==clear)
        {
            pin_text.setText("");
            card_text.setText("");
        } else if (e.getSource() == sign_up) {
            setVisible(false);
            new signup_one().setVisible(true);

        } else if (e.getSource()==login) {
            conn c=new conn();
            String card=card_text.getText();
            String pin=pin_text.getText();
            String query="select * from login where cardnumber = '"+card+"' and  pin = '"+pin+"'";
            try{
               ResultSet rs= c.s.executeQuery(query);
               if(rs.next()){
                   setVisible(false);
                   new Atm(pin).setVisible(true);
               }
               else {
                   JOptionPane.showMessageDialog(null,"Incorrect card number or pin");
               }


            }catch (Exception z){
                System.out.println(z.getMessage());
            }


        }
    }

    public static void main(String args[]){
        new Login();
    }

}
