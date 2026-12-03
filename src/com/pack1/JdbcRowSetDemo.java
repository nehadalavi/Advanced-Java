package com.pack1;

import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class JdbcRowSetDemo {
	static String url="jdbc:oracle:thin:@localhost:1521:free";
	static String uname="neha";
    static String pwd="1330";
    void meth1() {
    	try {
    		System.out.println("Implementing jdbcRowSet");
    		
      RowSetFactory rsf= RowSetProvider.newFactory();
     JdbcRowSet jrs= rsf.createJdbcRowSet();
     jrs.setUrl(url);
     jrs.setUsername(uname);
     jrs.setPassword(pwd);
     jrs.setCommand("select * from employee");
     jrs.execute();
     while(jrs.next()) {
     System.out.println(jrs.getString(1)+" "+jrs.getString(2)+" "+jrs.getString(3)+" "+jrs.getInt(4)+" "+jrs.getString(5));
     }
      
    	}
    	catch(Exception e) {
    		e.printStackTrace();
    		
    	}
    }
    public static void main(String[] args) {
    	JdbcRowSetDemo jrd=new JdbcRowSetDemo();
    	jrd.meth1();
		
	}

}
