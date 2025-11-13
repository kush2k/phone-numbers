package project;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class main 

{
    public static void main(String[] args)
    {   Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        Scanner obj = new Scanner(System.in);
        Scanner obj2 = new Scanner(System.in);

        try 
           {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/tdp?","root","Dinokushal1!");
            System.out.println("1. Alter phone numbers\n2. View phone numbers\n3. Add phone numbers\n4. Exit");
            int input2 = obj2.nextInt();
            if(input2 == 1)
            {   System.out.println("Altering phone numbers...");
                alter obj1 = new alter();
                obj1.update();               
            } 
            if(input2 == 4)
            {

                System.out.println("Exiting...");
                System.exit(0);
            }
            if(input2 == 3)
            {  
                access obj1 = new access();
                obj1.insert();
            }
            if(input2 == 2)
            {           
             stmt = conn.createStatement();
             rs = stmt.executeQuery("SELECT * FROM contacts");
 
            while(rs.next())
            {
                String data = rs.getString("Numbers");
                System.out.println(data);
            }
            }         
        }
        catch( Exception ex )
        {
            ex.printStackTrace();
        } finally 
        {
            try {
                if (rs != null) rs.close();
                if(stmt != null) stmt.close();
                if(conn != null) conn.close();

            }catch( Exception e )
            {
                e.printStackTrace();
            }
             
        }

    }
    
}
