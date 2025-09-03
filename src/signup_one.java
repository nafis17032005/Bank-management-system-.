import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import com.toedter.calendar.JDateChooser;

public class signup_one extends JFrame implements ActionListener {
    Label title,title1,name,father,dob,gender,email,adress,city,state,pincode;
    TextField namet,fathert,emailt,adresst,cityt,statet,pincodet;
    JRadioButton male,female,other;
    Button next;
    Long random;
    JDateChooser date;
    public signup_one(){
        setLayout(null);
        Random r=new Random();
        random=(Math.abs(r.nextLong()%9000L)+1000L);
        title=new Label("APPLICATION FORM NO."+random);
        title.setBounds(50,10,800,50);
        title.setFont(new Font("Osward",Font.BOLD,52));
        add(title);

        title1 =new Label(" PAGE 1:PERSONAL DETAILS");
        title1.setBounds(270,80,320,30);
        title1.setFont(new Font("Raleway",Font.BOLD,22));
        add(title1);

        name=new Label("NAME:");
        name.setBounds(50,150,100,30);
        name.setFont(new Font("Raleway",Font.BOLD,22));
        add(name);

        namet=new TextField(20);
        namet.setBounds(300,150,320,30);
        namet.setFont(new Font("Raleway",Font.BOLD,15));
        add(namet);

        father=new Label("FATHER'S NAME:");
        father.setBounds(50,220,200,30);
        father.setFont(new Font("Raleway",Font.BOLD,22));
        add(father);

        fathert=new TextField(20);
        fathert.setBounds(300,220,320,30);
        fathert.setFont(new Font("Raleway",Font.BOLD,15));
        add(fathert);

        dob=new Label("DATE OF BIRTH:");
        dob.setBounds(50,290,200,30);
        dob.setFont(new Font("Raleway",Font.BOLD,22));
        add(dob);

        date=new JDateChooser();
        date.setBounds(300,295,320,30);
        date.setForeground((Color.black));
        date.setFont(new Font("Raleway",Font.BOLD,15));
        add(date);

        gender=new Label("GENDER:");
        gender.setBounds(50,360,200,30);
        gender.setFont(new Font("Raleway",Font.BOLD,22));
        add(gender);

         male=new JRadioButton("male");
        male.setBounds(300,360,65,50);
        add(male);

         female=new JRadioButton("female");
        female.setBounds(400,360,90,50);
        add(female);

         other=new JRadioButton("other");
        other.setBounds(500,360,90,50);
        add(other);

        ButtonGroup selectGender=new ButtonGroup();
        selectGender.add(male);
        selectGender.add(female);
        selectGender.add(other);


        email=new Label("Email Adress:");
        email.setBounds(50,420,205,30);
        email.setFont(new Font("Raleway",Font.BOLD,30));
        add(email);

        emailt =new TextField(20);
        emailt.setBounds(300,420,320,30);
        emailt.setFont(new Font("Raleway",Font.BOLD,15));
        add(emailt);

        adress=new Label("Adress:");
        adress.setBounds(50,485,200,30);
        adress.setFont(new Font("Raleway",Font.BOLD,30));
        add(adress);

        adresst=new TextField(20);
        adresst.setBounds(300,485,320,30);
        adresst.setFont(new Font("Raleway",Font.BOLD,15));
        add(adresst);

        city=new Label("CITY:");
        city.setBounds(50,550,200,30);
        city.setFont(new Font("Raleway",Font.BOLD,30));
        add(city);

        cityt=new TextField(20);
        cityt.setBounds(300,550,320,30);
        cityt.setFont(new Font("Raleway",Font.BOLD,15));
        add(cityt);

        state=new Label("STATE:");
        state.setBounds(50,615,200,30);
        state.setFont(new Font("Raleway",Font.BOLD,30));
        add(state);

        statet=new TextField(20);
        statet.setBounds(300,615,320,30);
        statet.setFont(new Font("Raleway",Font.BOLD,15));
        add(statet);

        pincode=new Label("Pin Code:");
        pincode.setBounds(50,670,200,30);
        pincode.setFont(new Font("Raleway",Font.BOLD,30));
        add(pincode);

        pincodet=new TextField(20);
        pincodet.setBounds(300,670,320,30);
        pincodet.setFont(new Font("Raleway",Font.BOLD,15));
        add(pincodet);

        next=new Button("Next");
        next.setBounds(530,720,100,40);
        next.setBackground(Color.BLACK);
        next.setForeground(Color.white);
        add(next);
        next.addActionListener(this);

        setSize(900,850);
        setVisible(true);
        setLocation(300,10);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String formno=""+ random;
        String name=namet.getText();
        String father=fathert.getText();
        String dob= ((JTextField)date.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if(male.isSelected())
        {
            gender="male";
        } else if (female.isSelected()) {
            gender="female";

        } else if (other.isSelected()) {
            gender="other";

        }else  {
            JOptionPane.showMessageDialog(null, "please select gender");
        }
        String email=emailt.getText();
        String adress=adresst.getText();
        String city=cityt.getText();
        String state=statet.getText();
        String pin=pincodet.getText();

        try{
            if(name.equals("")){
                JOptionPane.showMessageDialog(null,"name is required");
            } else if (father.equals("")) {
                JOptionPane.showMessageDialog(null,"please fill father name");
            } else if (dob.equals("")) {
                JOptionPane.showMessageDialog(null, "please fill Date of Birth");
            }else if (email.equals("")) {
                JOptionPane.showMessageDialog(null, "please fill your email adress");
            }else if (city.equals("")) {
                JOptionPane.showMessageDialog(null, "please enter city");
            }else if (adress.equals("")) {
                JOptionPane.showMessageDialog(null, "please fill adress");
            }else if (state.equals("")) {
                JOptionPane.showMessageDialog(null, "please enter state");
            }else if (pin.equals("")) {
                JOptionPane.showMessageDialog(null, "please enter  pincode");
            }
            else {
                conn c=new conn();
                String query="insert into signup values('"+formno+"','"+name+"','"+father+"','"+dob+"','"+gender+"','"+email+"','"+adress+"','"+pin+"','"+state+"','"+city+"')";
                c.s.executeUpdate(query);
                setVisible(false);
                signup_two s2=new signup_two(formno);
                s2.setVisible(true);

            }

        }catch (Exception ex)
        {
            System.out.println(ex);

        }
    }


    public static void main(String [] args){
        new signup_one();
    }

}
