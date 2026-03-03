package Student_management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Student_view 
{
	public static void student_view() throws ClassNotFoundException, SQLException {
		Scanner sc=new Scanner(System.in);
		System.out.println(".............................");
		System.out.println(" 1.view Details \n 2.Edit\n 3.Delete\n 4.Exit");
		System.out.println("enter a option.");
		int num=sc.nextInt();
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/student_management?user=root && password=root");
	
		switch(num)
		{
		case 1:{
			System.out.println("..........................");
			System.out.println("enter student name");
			String s=sc.next();
			PreparedStatement ps=con.prepareStatement("select * from student_management where name=?");
			ps.setString(1, s);
			ResultSet rs=ps.executeQuery();
			System.out.println("Student details.");
			while(rs.next())
			{
				System.out.println("studentid:- "+rs.getInt(1)+" studentname:- "+rs.getString(2)+" student address:-"+rs.getString(3)+" student Mobile:-"+rs.getLong(4)+" student email:-"+rs.getString(5)+" student password:-"+rs.getString(6)+" sMarks:- "+rs.getDouble(7));
				
			}
			break;
		}
		case 2:{
			System.out.println("................");
			
			
			
			
			
			break;
		}
		case 3:{
			break;
		}
		case 4:{
			System.exit(0);
			break;
		}
		default:{
			System.out.println("enter valid option....");
		}
		}
	}
}
