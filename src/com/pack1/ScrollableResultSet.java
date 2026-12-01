package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ScrollableResultSet {
	static String driver="oracle.jdbc.OracleDriver";
	static String url="jdbc:oracle:thin:@localhost:1521:free";
	static String uname="neha";
	static String pwd="1330";
	Connection con=null;
	public Connection getConn() {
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
	void operation() throws SQLException {
//		Connection con = null;
		
		Statement stmt=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
		String query="select * from student";
		ResultSet rs=stmt.executeQuery(query);
		while(rs.next()) {
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));
		}
		System.out.println("=================================================");	
		while(rs.previous()) {
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));
		}
		System.out.println("=================================================");	
		System.out.println("First Record : ");
		rs.first();
		System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));
		System.out.println("=================================================");	
		System.out.println("Last Record : ");
		rs.last();
		System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));
		System.out.println("=================================================");	
		System.out.println("Display 4th record : ");
		rs.absolute(4);
		System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));
		
		System.out.println("=================================================");	
		System.out.println("Display 2nd record : ");
		
		rs.absolute(-2);
		System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));
		System.out.println("=================================================");	
		System.out.println("Display forward sencond record : ");
		
		rs.first();rs.relative(2);
		System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));
		
		System.out.println("=================================================");	
		System.out.println("Display backward first  record : ");
		rs.relative(-1);
		System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));
		
		System.out.println("=================================================");	
		  System.out.println("=================================================");

		    System.out.println("Is First : "+rs.isFirst());
		    System.out.println("Is Last : "+rs.isLast());
		    System.out.println("Is Before First : "+rs.isBeforeFirst());
		    System.out.println("Is After Last : "+rs.isAfterLast());

		    System.out.println("=================================================");
		    System.out.println("Before First : ");

		    rs.beforeFirst();

		    System.out.println("Is Before First : "+rs.isBeforeFirst());
		    System.out.println("Current Row : "+rs.getRow());

		    System.out.println("=================================================");

		    System.out.println("After Last : ");

		    rs.afterLast();

		    System.out.println("Is After Last : "+rs.isAfterLast());
		    System.out.println("Current Row : "+rs.getRow());

		    System.out.println("=================================================");

		    System.out.println("Current Row Number : ");

		    rs.absolute(4);

		    System.out.println("Current Row : "+rs.getRow());

		    System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));

		    rs.close();
		    stmt.close();
	    
	}
	
	
	public static void main(String[] args) throws SQLException {
		ScrollableResultSet srs=new ScrollableResultSet();
		
		 srs.getConn();
		 srs.operation();
	}

}
