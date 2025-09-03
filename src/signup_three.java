import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import java.math.*;
public class signup_three extends JFrame implements ActionListener{

    Label title,account_type,card_no,pin,service,digit,hint,pin_digit,pin_hint;
    JRadioButton saving,fixed,current,recurring;
    JCheckBox atm,internet,mobile,email,checkbook,statement,agree;
    Button submit,cancel;
    String formno;

    public signup_three( String formno) {
        setVisible(true);
        setLocation(350, 5);
        setLayout(null);
        setSize(800, 900);
        this.formno=formno;

        Font f = new Font("Releway", Font.BOLD, 17);

        title = new Label(" PAGE 3:ACCOUNT DETAILS");
        title.setBounds(200, 50, 500, 30);
        title.setFont(new Font("Raleway", Font.BOLD, 29));
        add(title);

        account_type = new Label("Account Type");
        account_type.setBounds(100, 150, 300, 30);
        account_type.setFont(new Font("Raleway", Font.BOLD, 29));
        add(account_type);

        saving = new JRadioButton("Saving Account");
        saving.setBounds(122, 190, 250, 30);
        add(saving);
        saving.setFont(f);

        fixed = new JRadioButton("Fixed Deposit Account");
        fixed.setBounds(400, 190, 300, 30);
        add(fixed);
        fixed.setFont(f);

        current = new JRadioButton("Current Account");
        current.setBounds(122, 230, 200, 30);
        add(current);
        current.setFont(f);

        recurring = new JRadioButton("Recurring Deposit Account");
        recurring.setBounds(400, 230, 300, 30);
        add(recurring);
        recurring.setFont(f);

        ButtonGroup b = new ButtonGroup();
        b.add(saving);
        b.add(fixed);
        b.add(current);
        b.add(recurring);

        card_no = new Label(" Card Number: ");
        card_no.setBounds(80, 320, 230, 30);
        card_no.setFont(new Font("Raleway", Font.BOLD, 30));
        add(card_no);

        hint = new Label(" Your 16  Digit Pin Number: ");
        hint.setBounds(100, 352, 230, 30);
        hint.setFont(new Font("Raleway", Font.BOLD, 12));
        add(hint);

        digit = new Label("XXXX-XXXX-XXXX-XXXX");
        digit.setBounds(350, 320, 400, 30);
        digit.setFont(new Font("Raleway", Font.BOLD, 30));
        add(digit);

        pin = new Label("PIN Number:");
        pin.setBounds(80, 420, 205, 30);
        pin.setFont(new Font("Raleway", Font.BOLD, 30));
        add(pin);

        pin_digit = new Label("XXXX");
        pin_digit.setBounds(350, 420, 205, 30);
        pin_digit.setFont(new Font("Raleway", Font.BOLD, 30));
        add(pin_digit);

        pin_hint = new Label(" you 4 digit password:");
        pin_hint.setBounds(80, 442, 205, 30);
        pin_hint.setFont(new Font("Raleway", Font.BOLD, 12));
        add(pin_hint);

        service = new Label("Service Required:");
        service.setBounds(80, 520, 300, 30);
        service.setFont(new Font("Raleway", Font.BOLD, 30));
        add(service);

        atm = new JCheckBox("ATM Card");
        atm.setBounds(80, 560, 200, 30);
        atm.setFont(f);
        add(atm);

        internet = new JCheckBox(" Internet Banking");
        internet.setBounds(350, 560, 200, 30);
        internet.setFont(f);
        add(internet);

        mobile = new JCheckBox(" Mobile Banking");
        mobile.setBounds(80, 600, 200, 30);
        mobile.setFont(f);
        add(mobile);

        email = new JCheckBox(" Email & SMS Alert");
        email.setBounds(350, 600, 200, 30);
        email.setFont(f);
        add(email);

        checkbook = new JCheckBox(" ChequeBook");
        checkbook.setBounds(80, 640, 200, 30);
        checkbook.setFont(f);
        add(checkbook);

        statement = new JCheckBox(" E-Statement");
        statement.setBounds(350, 640, 200, 30);
        statement.setFont(f);
        add(statement);


        agree = new JCheckBox("I Hereby declares that entered details are correct to the best of my knowledge");
        agree.setBounds(50, 700, 690, 30);
        agree.setFont(f);
        add(agree);

        submit = new Button("Submit");
        submit.setBounds(200, 740, 100, 45);
        submit.setForeground(Color.white);
        submit.setBackground(Color.BLACK);
        add(submit);
        submit.addActionListener(this);


        cancel = new Button("Cancel");
        cancel.setBounds(400, 740, 100, 45);
        cancel.setForeground(Color.white);
        cancel.setBackground(Color.BLACK);
        add(cancel);
        cancel.addActionListener(this);

    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==submit)
        {
            String accounttype=null;
            if(saving.isSelected()){

                accounttype="saving";
            }else if(current.isSelected()){
                accounttype="curent";
            }else if(fixed.isSelected()){
                accounttype="fixed";
            } else if (recurring.isSelected()) {
                accounttype="recuuring";
            }



            Random r=new Random();
           String  card_number=""+Math.abs(r.nextLong()%900000000l+161400000000l);
           String pin_number=""+Math.abs(r.nextLong()%9000l+1000l);

           String facilities=null;
           if(atm.isSelected()){
               facilities=facilities+"Atm Card";
           }else if(email.isSelected()){
               facilities=facilities+"Email & sms alert";
           }else if(internet.isSelected()){
               facilities=facilities+"internet banking";
           }else if(mobile.isSelected()){
               facilities=facilities+"mobile banking";
           }else if (checkbook.isSelected()){
               facilities=facilities+"checkbook";
           }else if(statement.isSelected()){
               facilities=facilities+"e-statement";
           }

           String agreement=null;
            if(agree.isSelected()) {
                agreement="agree";
            }
            try {
                if (agreement.equals("")) {
                    JOptionPane.showMessageDialog(null, "agree that all details are correct");
                }
            }catch (Exception d){
                System.out.println(d.getMessage());
            }

           try{
               if(accounttype.equals("")){
                   JOptionPane.showMessageDialog(null,"Account type is not selected");
               } else if(agree.equals("")){
                   JOptionPane.showMessageDialog(null,"please  select agreements");
               }

               else  {
                   conn c=new conn();
                   String query1="insert into signupthree values('"+formno+"','"+accounttype+"' ,'"+card_number+"','"+pin_number+"', '"+facilities+"')";
                   String query2="insert into login values('"+formno +"','"+card_number+"','"+pin_number+"')";
                   c.s.executeUpdate(query1);
                   c.s.executeUpdate(query2);

                   JOptionPane.showMessageDialog(null,"Card number:"+card_number+"\n pin:"+pin_number);
               }


           }catch (Exception en){
               System.out.println(en.getMessage());

           }

        } else if (e.getSource() == cancel) {
            setVisible(false);
            new signup_one().setVisible(true);

        }
    }

    public static void main(String [] args){
        new signup_three("");

    }
}
