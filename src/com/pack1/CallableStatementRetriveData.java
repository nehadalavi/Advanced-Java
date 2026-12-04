package com.pack1;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;
import java.util.Scanner;

public class CallableStatementRetriveData {
	static String driver="oracle.jdbc.OracleDriver";
	static String url="jdbc:oracle:thin:@localhost:1521:free";
	static String uname="neha";
	static String pwd="1330";
	Scanner sc=new Scanner(System.in);
	void studentData(){
		try {
			Class.forName(driver);
			Connection con = DriverManager.getConnection(url,uname, pwd);
			CallableStatement cstmt = con.prepareCall("{call retriveData(?,?,?,?,?,?)}");
			System.out.println("Enter Student id");
			int sid=sc.nextInt();
			cstmt.setInt(1, sid);
			cstmt.registerOutParameter(2,Types.VARCHAR);
			cstmt.registerOutParameter(3, Types.VARCHAR);
			cstmt.registerOutParameter(4, Types.NUMERIC);
			cstmt.registerOutParameter(5, Types.VARCHAR);
			cstmt.registerOutParameter(6, Types.NUMERIC);
			
			cstmt.execute();
			System.out.println("------------------Student Data------------------");
			System.out.println("Student id : "+sid);
			System.out.println("Student name : "+cstmt.getString(2));
			System.out.println("Student email : "+cstmt.getString(3));
			System.out.println("Student cid : "+cstmt.getInt(4));
			System.out.println("Student cname : "+cstmt.getString(5));
			System.out.println("Student  course fee : "+cstmt.getInt(6));
			
		}
		catch(Exception e) {
			e.printStackTrace();
			
		}
		
		
	}
	public static void main(String[] args) {
		CallableStatementRetriveData cst=new CallableStatementRetriveData();
		cst.studentData();
	}

}
