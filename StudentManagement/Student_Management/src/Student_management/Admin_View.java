package Student_management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Admin_View
{
	public static void Admin_method()throws ClassNotFoundException , SQLException  {
		Scanner sc=new Scanner(System.in);
		System.out.println("................................");
		System.out.println(" 1.ViewDetails \n 2.Find Student\n 3.Update\n 4.Delete\n 5.GoBack\n 6.Exit");
		System.out.println("please enter your option");
		int input1=sc.nextInt();
	
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/student_management?user=root && password=root");
		
		while(true)
		{
			switch(input1)
			{
			case 1:{
				System.out.println(".................................");
				Statement s=con.createStatement();
				ResultSet rs=s.executeQuery("select * from student_management");
				System.out.println("Student details.");
				while(rs.next())
				{
					System.out.println("studentid:- "+rs.getInt(1)+" studentname:- "+rs.getString(2)+" student address:-"+rs.getString(3)+" student Mobile:-"+rs.getLong(4)+" student email:-"+rs.getString(5)+" student password:-"+rs.getString(6)+" sMarks:- "+rs.getDouble(7));
					
				}
				break;
			}
			case 2:{
				System.out.println("........................................");
				System.out.println("finding student");
				System.out.println("enter student name");
				String s=sc.next();
				PreparedStatement ps=con.prepareStatement("select * from student_management where name=?");
				ps.setString(1, s);
				ResultSet rs=ps.executeQuery();
				System.out.println("Student details.");
				System.out.println("................................");
				if(rs.next())
				{
					System.out.println("studentid:- "+rs.getInt(1)+" studentname:- "+rs.getString(2)+" student address:-"+rs.getString(3)+" student Mobile:-"+rs.getLong(4)+" student email:-"+rs.getString(5)+" student password:-"+rs.getString(6)+" sMarks:- "+rs.getDouble(7));
					
				}
				else
					System.out.println("student not found.....");
				break;
			}
			case 3:{
				while(true)
				{
					System.out.println(".....................................");
					System.out.println("you want to update..");
					System.out.println(" 1.student name\n 2.student address\n 3.contact\n 4.email\n 5.password\n 6.mark");
					int num=sc.nextInt();
					switch(num) {
					case 1:{
						System.out.println("enter the student id to update");
						int s=sc.nextInt();
						System.out.println("enter the student name to update");
						String n=sc.next();
						PreparedStatement ps=con.prepareStatement("update student_management set name=? where Sid=? ");
						ps.setString(1, n);
						ps.setInt(2, s);
						ps.executeUpdate();
						System.out.println("updated succesfully");
						break;
					}
					case 2:{
						System.out.println("enter the student name to update");
						String s=sc.next();
						System.out.println("enter the student address to update");
						String n=sc.next();
						PreparedStatement ps=con.prepareStatement("update student_management set address=? where name=? ");
						ps.setString(1, n);
						ps.setString(2, s);
						ps.executeUpdate();
						System.out.println("updated succesfully");
						break;
					}
					case 3:{
						System.out.println("enter the student contact to update");
						long s=sc.nextLong();
						System.out.println("enter the student name to update");
						String n=sc.next();
						PreparedStatement ps=con.prepareStatement("update student_management set contact=? where name=? ");
						ps.setLong(1, s);
						ps.setString(2, n);
						ps.executeUpdate();
						System.out.println("updated succesfully");
						break;
					}
					case 4:{
						System.out.println("enter the student email to update");
						String s=sc.next();
						System.out.println("enter the student name to update");
						String n=sc.next();
						PreparedStatement ps=con.prepareStatement("update student_management set email=? where name=? ");
						ps.setString(1, s);
						ps.setString(2, n);
						ps.executeUpdate();
						System.out.println("updated succesfully");
						break;
					}
					case 5:{
						System.out.println("enter the student password to update");
						String s=sc.next();
						System.out.println("enter the student name to update");
						String n=sc.next();
						PreparedStatement ps=con.prepareStatement("update student_management set password=? where name=? ");
						ps.setString(1, s);
						ps.setString(2, n);
						ps.executeUpdate();
						System.out.println("updated succesfully");
						break;
					}
					case 6:{
						System.out.println("enter the student marks to update");
						Double s=sc.nextDouble();
						System.out.println("enter the student name to update");
						String n=sc.next();
						PreparedStatement ps=con.prepareStatement("update student_management set marks=? where name=? ");
						ps.setDouble(1, s);
						ps.setString(2, n);
						ps.executeUpdate();
						System.out.println("updated succesfully");
						break;
					}
					default:{
						System.out.println("enter valid choice");
					}
					break;
					}
					break;
				}
				break;
			}
			case 4:{
				System.out.println("................................");
				System.out.println("delete");
				System.out.println("enter student name to delete");
				String s=sc.next();
				PreparedStatement ps=con.prepareStatement("delete  from student_management where name=?");
				ps.setString(1, s);
				ps.executeUpdate();
				System.out.println("deleted succesfully...");
				break;
			}
			case 5:{
				break;
			}
			case 6:{
				System.exit(0);
				
			}
			default:{
				System.out.println("please enter a valid option");
			}
			}
			break;
			
		}
		
	}
}
