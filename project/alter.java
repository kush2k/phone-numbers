package project;
import java.util.Scanner;
import java.sql.*;
public class alter {
public void update()
{   
    Scanner obj = new Scanner(System.in);
    System.out.println("Enter the old phone number(???-???-????):");
    String oldnum = obj.nextLine();
    System.out.println("Enter the new phone number(???-???-????):");
    String newnum = obj.nextLine();
    Connection conn = null;
    try 
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/tdp?", "root", "Dinokushal1!");
        PreparedStatement ps = conn.prepareStatement("UPDATE contacts SET Numbers = ? WHERE Numbers = ?");
        ps.setString(1, newnum);
        ps.setString(2, oldnum);
        int rowsAffected = ps.executeUpdate();
        if (rowsAffected > 0)
        {
            System.out.println("UPDATE SUCCESSFUL");
        }
        else
        {
            System.out.println("NO RECORD FOUND WITH THE GIVEN OLD PHONE NUMBER");
        }
    }
    catch(Exception e)
    {
        System.out.println("UPDATE FAILED");
        e.printStackTrace();
    }
    finally 
    {
        try
        {
            if(conn != null) conn.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

    }
}
}
