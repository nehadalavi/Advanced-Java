package com.pack1;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class CallableStatement2 {
	String driver="oracle.jdbc.OracleDriver";
	String url="jdbc:oracle:thin:@localhost:1521:free";
	String uname="neha";
	String pwd="1330";
	Scanner sc=new Scanner (System.in);
	void meth1() {
		try {
		Class.forName(driver);
		Connection con =DriverManager.getConnection(url, uname, pwd);
		CallableStatement cst=con.prepareCall("{call CustomerAddress(?,?,?,?,?,?,?,?)}");
		System.out.println("Enter customer id");
		int cid=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter customer name");
		String cname=sc.nextLine();
		System.out.println("Enter customer email id");
		String email=sc.nextLine();
		System.out.println("Enter customer phone no.");
		int phone =sc.nextInt();
		System.out.println("Enter customer Address id");
		int addid=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter customer city ");
		String city=sc.nextLine();
		System.out.println("Enter customer state");
		String state=sc.nextLine();
		System.out.println("Enter customer pincode");
		int pincode=sc.nextInt();
		cst.setInt(1, cid);
		cst.setString(2, cname);
		cst.setString(3, email);
		cst.setInt(4,phone);
		cst.setInt(5, addid);
		cst.setString(6, city);
		cst.setString(7, state);
		cst.setInt(8, pincode);
		cst.execute();
		System.out.println("Data inserted succesfully");
		}
		catch(Exception e) {
			e.printStackTrace();
			
		}
	}
	public static void main(String[] args) {
		CallableStatement2 cst2=new CallableStatement2 ();
		cst2.meth1();
	}

}
