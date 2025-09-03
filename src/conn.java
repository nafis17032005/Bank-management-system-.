import java.sql.*;
public class conn {
    Connection cs;
    Statement s;
    public conn(){

        try{
            cs= DriverManager.getConnection("jdbc:mysql://localhost:3306/bank","root","nafis");
            s=cs.createStatement();

        }catch (Exception e){

        }
    }
}
