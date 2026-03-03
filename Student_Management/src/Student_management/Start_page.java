package Student_management;

import java.sql.SQLException;
import java.util.Scanner;

public class Start_page 
{
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Scanner sc=new Scanner(System.in);
		System.out.println("Welcome");
		while(true)
		{
			System.out.println("................................");
			System.out.println(" 1.Admin\n 2.user \n 3.Exit");
			System.out.println("please enter a option");
			int input=sc.nextInt();
			switch(input) {
			case 1:{
				while(true) {
					System.out.println("................................");
					System.out.println(" 1.Login \n 2.GoBack");
					System.out.println("please enter a option");
					int in=sc.nextInt();
					switch(in)
					{
					case 1:{
						try {
							Admin_View.Admin_method();
						} catch (ClassNotFoundException | SQLException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
					case 2:{
						break;
					}
					default:{
						System.out.println("please enter a valid option");
					}
					}
					break;
					
				}
			}
			break;
			case 2:{
				Student_Management.user_method();
				break;
			}
			case 3:{
				System.exit(0);
			}
			break;
			default:{
				System.out.println("enter valid option");
			}
			}
		}
	}
}
