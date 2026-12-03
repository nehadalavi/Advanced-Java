package com.pack1;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class CalableStatement1 {
	 static String driver = "oracle.jdbc.OracleDriver";
	    static String url = "jdbc:oracle:thin:@localhost:1521:free";
	    static String uname = "neha";
	    static String pwd = "1330";
	    Scanner sc =new Scanner (System.in);
	    void meth1() {
	    	System.out.println("Implementing callable");
	    	try {
	    		Class.forName(driver);
	    		Connection con=DriverManager.getConnection(url,uname,pwd);
	    		CallableStatement cst=con.prepareCall("{call RegisterStudent(?,?,?,?,?,?)}");
	    		System.out.println("Enter student id");
	    		int sid=sc.nextInt();
	    		sc.nextLine();
	    		System.out.println("Enter Student name");
	    		String sname =sc.nextLine();
	    		System.out.println("Enter Student email");
	    		String email =sc.nextLine();
	    		System.out.println("Enter Course id");
	    		int cid=sc.nextInt();
	    		sc.nextLine();
	    		System.out.println("Enter Course name");
	    		String cname=sc.nextLine();
	    		
	    		System.out.println("Enter Course Fee");
	    		int fee=sc.nextInt();
	    		cst.setInt(1, sid);
	    		cst.setString(2, sname);
	    		cst.setString(3, email);
	    		cst.setInt(4, cid);
	    		cst.setString(5, cname);
	    		cst.setInt(6, fee);
	    		System.out.println("Data Inserted");
	    		cst.execute();
	    		
	    	}
	    	catch(Exception e) {
	    		e.printStackTrace();
	    		
	    	}
	    }
	    public static void main(String[] args) {
	    	CalableStatement1 cst1=new CalableStatement1();
	    	cst1.meth1();
			
		}
	    

}
