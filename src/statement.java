import java.awt.*;
import javax.swing.*;
import java.sql.*;
public class statement extends JFrame {
    String pin;
    public statement(String pin){
        this.pin=pin;
        setLayout(null);

        ImageIcon i=new ImageIcon(ClassLoader.getSystemResource("icons/images.jpeg"));
        Image i2=i.getImage().getScaledInstance(500,400,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,500,400);
        add(image);

        Label l=new Label("Virtual Bank");
        l.setBounds(160,50,134,30);
        l.setFont(new Font("Relaway",Font.BOLD,22));
        l.setBackground(Color.LIGHT_GRAY);
        image.add(l);

        Label l2=new Label();
        l2.setFont(new Font("Relaway",Font.BOLD,16));
        l2.setBounds(60,140,228,20);
        l2.setBackground(Color.LIGHT_GRAY);
        image.add(l2);

        Label date=new Label("date");
        date.setBounds(20,200,227,16);
        date.setFont(new Font("Relaway",Font.BOLD,16));
        date.setBackground(Color.LIGHT_GRAY);
        image.add(date);

        Label type=new Label("type");
        type.setBounds(290,200,74,16);
        type.setFont(new Font("Relaway",Font.BOLD,16));
        type.setBackground(Color.LIGHT_GRAY);
        image.add(type);

        Label amount=new Label("amount");
        amount.setBounds(400,200,70,16);
        amount.setFont(new Font("Relaway",Font.BOLD,16));
        amount.setBackground(Color.LIGHT_GRAY);
        image.add(amount);

        try{
            conn c=new conn();
            ResultSet r= c.s.executeQuery("select * from login where pin='"+pin+"'");
            while (r.next()){
                l2.setText("Card Number:"+r.getString("cardnumber").substring(0,4)+"XXXXXXXX");
            }


        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        try{
            conn c=new conn();
            ResultSet r=c.s.executeQuery("select * from bank where pin='"+pin+"'");
            while(r.next()){

            date.setText(r.getString("date"));
            type.setText(r.getString("type"));
            amount.setText(r.getString("amount"));
            }

        }catch (Exception y){
            System.out.println(y.getMessage());
        }

        setVisible(true);
        setSize(500,400);
        setLocation(50,20);

    }

    public static void main(String [] args){
        new statement("");
    }
}
