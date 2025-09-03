import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;

public class withdraw extends JFrame implements ActionListener {
    TextField t1;
    Button withdraw,cancel;
    String pin;
    public withdraw(String pin){

        setLayout(null);
        this.pin=pin;

        ImageIcon i=new ImageIcon(ClassLoader.getSystemResource("icons/Screenshot 2024-11-30 080923.png"));
        Image i2= i.getImage().getScaledInstance(900,1200,Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,850,850);
        add(image);

        Label l=new Label("enter the withdraw amount");
        l.setBounds(160,175,330,35);
        l.setFont(new Font("Raleway",Font.BOLD,27));
        l.setForeground(Color.BLACK);
        l.setBackground(Color.LIGHT_GRAY);
        image.add(l);

        t1=new TextField(20);
        t1.setBounds(188,233,260,35);
        image.add(t1);

        withdraw=new Button("withdraw");
        withdraw.setBounds(200,300,100,40);
        image.add(withdraw);
        withdraw.addActionListener(this);

        cancel=new Button("Back");
        cancel.setBounds(340,300,100,40);
        image.add(cancel);
        cancel.addActionListener(this);

        setSize(850,850);
        setVisible(true);
        setLocation(300,0);
    }
    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==withdraw){
            String add=t1.getText();
            Date date=new Date();
            if(add.equals("")){
                JOptionPane.showMessageDialog(null,"please enter the amount");
            }else {
                try {
                    conn c = new conn();
                    String query = "insert into bank values('" + pin + "','" + date + "','withdraw','" + add + "')";
                    c.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Rs "+add+" withdraw Successfully");
                    setVisible(false);
                    new Atm(pin).setVisible(true);
                }catch (Exception E){
                    System.out.println(E.getMessage());
                }


            }

        }else if(e.getSource()==cancel){
            setVisible(false);
            new Atm(pin).setVisible(true);

        }

    }

    public static void main(String [] args){

        new withdraw("");
    }


}
