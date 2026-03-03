package Student_management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Student_Management 
{
	public static void user_method() throws ClassNotFoundException, SQLException {
		Scanner sc=new Scanner(System.in);
		while(true) {
			System.out.println("................................");
			System.out.println(" 1.create Account \n 2.login \n 3.Exit \n 4.Goback");
			System.out.println("please enter a option");
			int opt1= sc.nextInt();
			 
				switch(opt1)
				{
				case 1:{
					while(true) {
						System.out.println("................................");
						System.out.println(" 1.yes\n 2.GoBack");
						System.out.println("please enter a option");
						int inp=sc.nextInt();
						switch(inp) {
						
						case 1:{
							
							try {
								Class.forName("com.mysql.cj.jdbc.Driver");
								Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/student_management?user=root &&password=root");
								PreparedStatement ps=con.prepareStatement("insert into student_management values (?,?,?,?,?,?,?)");
								System.out.println("enter Student id");
								int id=sc.nextInt();
								ps.setInt(1,id );
								
								
								System.out.println("Enter student name");
								String sname=sc.next();
								ps.setString(2, sname);
								
								System.out.println("Enter student address");
								String saddress=sc.next();
								ps.setString(3, saddress);
								
								System.out.println("Enter student mobile number");
								long mobile=sc.nextLong();
								ps.setLong(4, mobile);
								
								
								System.out.println("Enter student email");
								String email=sc.next();
								ps.setString(5, email);
								
								System.out.println("Enter student password");
								String password=sc.next();
								ps.setString(6, password);
								
								System.out.println("Enter student marks");
								Double marks=sc.nextDouble();
								ps.setDouble(7, marks);
								
								ps.executeUpdate();
								System.out.println("Details Added Successfully.....");
								break;
								
							} catch (ClassNotFoundException | SQLException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
							
						}
						case 2:{
							
							break;
						}
						default:{
							System.out.println("enter the valid option.");
						}
						break;
						}
						
						break;
					}
					break;
					}
		
				case 2:{
					System.out.println("................................");
					System.out.println(" 1.Email&Password\n 2.Mobile&OTP \n 3.GoBack");
					System.out.println("please enter a option");
					int inp=sc.nextInt();
					switch(inp) {
					
					case 1:{
						System.out.println("Enter your Email");
						String s=sc.next();
						System.out.println("Enter Your Password");
						String pass=sc.next();
						try {
							Class.forName("com.mysql.cj.jdbc.Driver");
							Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/student_management?user=root && password=root");
							PreparedStatement ps=con.prepareStatement("select * from student_management where email=? and password=?");
							ps.setString(1,s);
							ps.setString(2, pass);
							ResultSet rs=ps.executeQuery();
							if(rs.next())
							{
								System.out.println("WELCOME USER....");
								Student_view.student_view();
							}
							else
							{
								System.out.println("In-valid email and password");
							}
						}
						catch(ClassNotFoundException | SQLException e) {
							
						}
						break;
					}
					case 2:{
						
						System.out.println("enter your mobile number");
						long num=sc.nextLong();
						
						System.out.println("enter otp");
						int given_otp=3651;
						System.out.println(given_otp);
						int otp=sc.nextInt();
							if(given_otp==otp) {
								System.out.println(num);
								Student_view.student_view();
							}
								else
								{
									System.out.println("enter valid otp...");
									break;
								}
						}
					case 3:{
						
						break;
					}
					default:{
						System.out.println("enter valid option");
					}
					
					break;
					}
					
					break;
				}
				case 3:{
					System.exit(opt1);
				}
				case 4:{
					Start_page.main(null);
				}
				default:{
					System.out.println("please enter valid option.");
				}
			}
			
		}
			
	}
}

