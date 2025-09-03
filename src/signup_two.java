import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
public class signup_two extends JFrame implements ActionListener {
    Label title1,name,father,dob,gender,email,adress,city,state;
    JComboBox religion,income,education,occupation;
    Button next;
    TextField pan,aadhar;
    JRadioButton yes,no,eyes,eno;
    String formno;
    public signup_two(String formno) {
        this.formno = formno;
        setLayout(null);

        title1 = new Label(" PAGE 2: ADDITONSL DETAILS");
        title1.setBounds(200, 50, 500, 30);
        title1.setFont(new Font("Raleway", Font.BOLD, 29));
        add(title1);

        name = new Label("RELIGION:");
        name.setBounds(50, 150, 120, 30);
        name.setFont(new Font("Raleway", Font.BOLD, 22));
        add(name);

        String varreligion[]={"Muslim","hindu","sikh","cristian","other"};
        religion= new JComboBox(varreligion);
        religion.setBounds(300,150,400,30);
        add(religion);

        father = new Label("INCOME:");
        father.setBounds(50, 220, 200, 30);
        father.setFont(new Font("Raleway", Font.BOLD, 22));
        add(father);

        String varincome[]={"null","more than 100000","more than 2 lakh","more than 5 lakh ","more than 10 lakh","Rich"};
        income=new JComboBox(varincome);
        income.setBounds(300,220,400,30);
        add(income);

        dob = new Label(" EDUCATION: ");
        dob.setBounds(42, 290, 200, 30);
        dob.setFont(new Font("Raleway", Font.BOLD, 22));
        add(dob);

        String vareducation[]= {"uneducated","10th/12th pass","graduate","mastrer graduate","boht pdha likkha"};
        education=new JComboBox(vareducation);
        education.setBounds(300,295,400,30);
        add(education);

        gender = new Label("OCCUPATION:");
        gender.setBounds(45, 360, 200, 30);
        gender.setFont(new Font("Raleway", Font.BOLD, 22));
        add(gender);

        String varoccu[]={"farmer","coporate employe","nulla","student","business","other"};
        occupation=new JComboBox(varoccu);
        occupation.setBounds(300, 360, 400, 30);
        add(occupation);


        email = new Label("PAN Number:");
        email.setBounds(46, 420, 205, 30);
        email.setFont(new Font("Raleway", Font.BOLD, 22));
        add(email);

        pan=new TextField();
        pan.setBounds(300,420,400,30);
        pan.setFont(new Font("Raleway",Font.BOLD,15));
        add(pan);


        adress = new Label("Aadhar Number:");
        adress.setBounds(50, 485, 200, 30);
        adress.setFont(new Font("Raleway", Font.BOLD, 25));
        add(adress);

        aadhar=new TextField();
        aadhar.setBounds(300,485,400,30);
        aadhar.setFont(new Font("Raleway",Font.BOLD,15));
        add(aadhar);

        city = new Label("Senior Citizen:");
        city.setBounds(50, 570, 200, 30);
        city.setFont(new Font("Raleway", Font.BOLD, 22));
        add(city);

        yes=new JRadioButton("yes");
        yes.setBounds(300,550,100,70);
        add(yes);

        no=new JRadioButton("no");
        no.setBounds(500,550,100,70);
        add(no);

        ButtonGroup selectcitizen=new ButtonGroup();
        selectcitizen.add(yes);
        selectcitizen.add(no);

        state = new Label("Existing Account:");
        state.setBounds(50, 650, 200, 30);
        state.setFont(new Font("Raleway", Font.BOLD, 22));
        add(state);

        eyes =new JRadioButton("yes");
        eyes.setBounds(300, 630, 80, 70);
        add(eyes);

        eno =new JRadioButton("No");
        eno.setBounds(500, 630, 80, 70);
        add(eno);

        ButtonGroup selectaccont=new ButtonGroup();
        selectaccont.add(eno);
        selectaccont.add(eyes);

        next = new Button("Next");
        next.setBounds(600, 720, 100, 40);
        next.setBackground(Color.BLACK);
        next.setForeground(Color.white);
        add(next);
        next.addActionListener(this);


        setSize(900, 850);
        setVisible(true);
        setLocation(300, 10);

    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String caste=(String) religion.getSelectedItem();
        String salary= (String) income.getSelectedItem();
        String study=(String) education.getSelectedItem();
        String work=(String) occupation.getSelectedItem();
        String seniorcitizen=null;
        if(yes.isSelected()){
            seniorcitizen="yes";
        } else if (no.isSelected()) {
            seniorcitizen="no";
        }

        String existing_account=null;
        if(eyes.isSelected()){
            existing_account="yes";
        }else if(eno.isSelected()){
            existing_account="no";
        }

        String pan_card=pan.getText();
        String aadhar_card=aadhar.getText();

        try{
            conn c=new conn();
            String query="insert into signuptwo values('"+formno+"','"+caste+"','"+salary+"','"+study+"','"+work+"','"+seniorcitizen+"','"+existing_account+"','"+pan_card+"','"+aadhar_card+"')";
            c.s.executeUpdate(query);
            setVisible(false);
            new signup_three(formno).setVisible(true);

        }catch (Exception ey){

            System.out.println(ey.getMessage());
        }

    }



    public static void main(String [] args)
    {
        new signup_two("");
    }


}
