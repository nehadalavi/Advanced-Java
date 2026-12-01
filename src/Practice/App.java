
package Practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class App {

    String driver = "oracle.jdbc.OracleDriver";
    String dbUrl = "jdbc:oracle:thin:@localhost:1521:FREE";
    String uname = "neha";
    String pwd = "1330";

    void connect() {

        System.out.println("Connection started");

        try {

            Class.forName(driver);

            Connection con = DriverManager.getConnection(dbUrl, uname, pwd);

            System.out.println("Connection created..");

            Statement stmt = con.createStatement();

            System.out.println("Statement created");

            ResultSet rs = stmt.executeQuery("SELECT * FROM EMP");

            System.out.println("Query executing");

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " " + rs.getString(2)
                );
            }

            rs.close();
            stmt.close();
            con.close();

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        App jd = new App();
        jd.connect();
    }
}
