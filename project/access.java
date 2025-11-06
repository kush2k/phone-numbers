package project;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Scanner;
public class access
{   
    public void insert()
    {  
         //user input (phone numbers)
        String phoneBlock;
        Scanner obj3 = new Scanner(System.in);
        System.out.println("Enter phone numbers(???-???-????) associated with the group chat separated by commas:");
        phoneBlock = obj3.nextLine();
        String[] numbers = phoneBlock.split(",");
        //database connection
        Connection conn = null;
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/tdp?", "root", "Dinokushal1!");
            PreparedStatement ps;
            for(int i = 0; i < numbers.length; i++)
            {
                numbers[i] = numbers[i].trim();
                ps = conn.prepareStatement("INSERT INTO contacts (Numbers) VALUES('" + numbers[i] + "')");
                ps.executeUpdate();
            }
            System.out.println("Data inserted successfully");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            try {
                if(conn != null) conn.close();
            }catch( Exception e)
            {
                e.printStackTrace();
            }
            }
        }

}