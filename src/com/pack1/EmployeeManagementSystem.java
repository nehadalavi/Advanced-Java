package com.pack1;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class EmployeeManagementSystem {
	static String driver="oracle.jdbc.OracleDriver";
	static String url="jdbc:oracle:thin:@localhost:1521:free";
	static String uname="neha";
	static String pwd="1330";
	public Connection getConn() {
		Connection con=null;
		try {
			Class.forName(driver);
			con=DriverManager.getConnection(url, uname, pwd);
			System.out.println("connected");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return con;
	}
	
	void empOperations() {
		try {
		Scanner sc=new Scanner(System.in);
		Connection con=getConn();
		Statement stmt1=con.createStatement();
		while(true) {
			System.out.println("================================");
			System.out.println(" EMPLOYEE MANAGEMENT SYSTEM");
			System.out.println("================================");
			System.out.println("1. Add Employee");
			System.out.println("2. View All Employees");
			System.out.println("3. Search Employee");
			System.out.println("4. Update Employee");
			System.out.println("5. Delete Employee");
			System.out.println("6. Find Highest Salary");
			System.out.println("7. Find Employees by Department");
			System.out.println("8. Exit");
			
			System.out.println("Enter your choice:");
			int choice=sc.nextInt();
				switch(choice) {
				case 1:
					System.out.println("Adding Employee ");
					System.out.println("Enter emp ID");
					int emp_id=sc.nextInt();
					System.out.println("Enter emp name");
					sc.nextLine();
					String name =sc.nextLine();
					
					System.out.println("Enter emp age");
					int age = sc.nextInt();
					System.out.println("Enter emp Department");
					sc.nextLine();
					String department=sc.nextLine();
					System.out.println("Enter emp Salary");
					
					int salary=sc.nextInt();
					System.out.println("Enter emp Email");
					sc.nextLine();
					String email=sc.nextLine();
					String query="insert into emp01 values ("+ emp_id+",'"+name+"',"+age+",'"+department+"',"+salary+",'"+email+"')";
				
				
					
					int result=stmt1.executeUpdate(query);
					if(result>0) {
						System.out.println("Employee added successfully.");
					}
					break;
				case 2:
					System.out.println("View All Employees");
					String query1="select * from emp01";
					ResultSet rs1=stmt1.executeQuery(query1);
					while(rs1.next()) {
						System.out.println(rs1.getInt(1)+" "+rs1.getString(2)+" "+rs1.getInt(3)+" "+rs1.getString(4)+" "+rs1.getInt(5)+" "+rs1.getString(6));
					}
					break;
				case 3:
					System.out.println("Search Employee");
					System.out.println("Enter ID for search Employee");
					int searchId=sc.nextInt();
					String query2="select *from emp01 where emp_ID= "+searchId;
					
					ResultSet rs2=stmt1.executeQuery(query2);
					if(rs2.next()) {
						System.out.println(rs2.getInt(1)+" "+rs2.getString(2)+" "+rs2.getInt(3)+" "+rs2.getString(4)+" "+rs2.getInt(5)+" "+rs2.getString(6));
						
					}
					else {
						System.out.println("Employee Not found");
					}
					break;
					
				case 4:
					
					  System.out.println("Enter Employee ID:");
					    int updateId = sc.nextInt();

					    System.out.println("Enter New Salary:");
					    double newSalary = sc.nextDouble();

					    String query4 = "UPDATE emp01 SET salary = "
					            + newSalary + " WHERE emp_id = " + updateId;

					    int result3 = stmt1.executeUpdate(query4);

					    if (result3 > 0) {
					        System.out.println("Employee Salary Updated Successfully.");
					    } else {
					        System.out.println("Employee Not Found.");
					    }

					
					break;
					
					
					
				case 5:
					System.out.println("Delete Employee details");
					System.out.println("Enter ID for Delete Employee details ");
					int deleteId=sc.nextInt();
					String query3="delete from emp01 where emp_id = "+deleteId;
					int result1=stmt1.executeUpdate(query3);
					if(result1>0) {
						System.out.println("Employee Details Deleted ");
					}
					else {
						System.out.println("ID not found");
					}
					break;
					
				case 6:
					System.out.println("Find Highest Salary");
					 String query5 = "SELECT * FROM emp01 WHERE salary = "
				                + "(SELECT MAX(salary) FROM emp01)";

				        ResultSet rs3 = stmt1.executeQuery(query5);
				        if(rs3.next()) {
				        	System.out.println(rs3.getInt(1)+" "+rs3.getString(2)+" "+rs3.getInt(3)+" "+rs3.getString(4)+" "+rs3.getInt(5)+" "+rs3.getString(6));
				        	
				        }
				        else {
				        	System.out.println("Employee not found");
				        }
				case 7:
					System.out.println("Find Employees by Department");
					int searchdept=sc.nextInt();
					String query6="select * from emp01 where department ="+searchdept;
					ResultSet rs4 = stmt1.executeQuery(query6);
			        if(rs4.next()) {
			        	System.out.println(rs4.getInt(1)+" "+rs4.getString(2)+" "+rs4.getInt(3)+" "+rs4.getString(4)+" "+rs4.getInt(5)+" "+rs4.getString(6));
			        	
			        }
			        else {
			        	System.out.println("Employee not found");
			        }
				case 8:
					System.out.println("Exit");
					System.exit(0);
				    break;
			  default:
				  System.out.println("Enter valid number");
				  
					
				
				}
				
		}
		}
			catch(Exception e) {
				e.printStackTrace();
				
			}
		}
	
	
public static void main(String[] args) {
	EmployeeManagementSystem ems= new EmployeeManagementSystem();
	ems.getConn();
	ems.empOperations();
}
}

