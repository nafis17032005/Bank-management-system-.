import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import javax.swing.*;
public class pin_change extends JFrame implements ActionListener {

String pin;
Button change,back;
    JPasswordField t1,t2;

    public pin_change( String pin){
        this.pin=pin;
        setLayout(null);

        ImageIcon i=new ImageIcon(ClassLoader.getSystemResource("icons/Screenshot 2024-11-30 080923.png"));
        Image i2=i.getImage().getScaledInstance(900,1200,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,850,850);
        add(image);

        Label l=new Label("enter the New Pin");
        l.setBounds(200,175,235,35);
        l.setFont(new Font("Raleway",Font.BOLD,27));
        l.setForeground(Color.BLACK);
        l.setBackground(Color.LIGHT_GRAY);
        image.add(l);

        Label npin=new Label ("New pin ");
        npin.setBounds(185,233,100,46);
        npin.setForeground(Color.BLACK);
        npin.setBackground(Color.LIGHT_GRAY);
        npin.setFont(new Font("Raleway", Font.BOLD, 22));
        image.add(npin);


        Label l2=new Label("New Pin");
        l2.setBounds(185,298,100,46);
        l2.setBackground(Color.LIGHT_GRAY);
        l2.setForeground(Color.BLACK);
        l2.setFont(new Font("Raleway", Font.BOLD, 22));
        image.add(l2);

        t1 =new JPasswordField(20);
        t1.setBounds(300,233,150,46);
        t1.setFont(new Font("Raleway",Font.BOLD,22));
        image.add(t1);

        t2 =new JPasswordField(20);
        t2.setBounds(300,298,150,46);
        t2.setFont(new Font("Raleway",Font.BOLD,22));
        image.add(t2);

        change=new Button("CHANGE");
        change.setBounds(200,390,100,50);
        image.add(change);
        change.addActionListener(this);

        back=new Button("BACK");
        back.setBounds(360,390,100,50);
        image.add(back);
        back.addActionListener(this);


        setSize(850,850);
        setVisible(true);
        setLocation(300,0);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==back){
            setVisible(false);
            new Atm(pin).setVisible(true);
        }
        String pin1=t1.getText();
        String pin2=t2.getText();
        if (e.getSource() == change) {

            if (!pin1.equals(pin2)) {
                JOptionPane.showMessageDialog(null, "pin doesn't match");
            }else {
                try {
                    conn c = new conn();
                    String query1 = "update bank set pin='" + pin1 + "'where pin='" + pin + "'";
                    String query2 = "update login set pin='" + pin1 + "'where pin='" + pin + "'";
                    String query3 = "update signupthree set pin_number='" + pin1 + "'where pin_number='" + pin + "'";

                    c.s.executeUpdate(query1);
                    c.s.executeUpdate(query2);
                    c.s.executeUpdate(query3);
                    JOptionPane.showMessageDialog(null, "pin changed successfully");
                } catch (Exception ec) {
                    System.out.println(ec.getMessage());
                }
            }
        }

    }
    public static void main(String args[]){
        new pin_change("");
    }


}
