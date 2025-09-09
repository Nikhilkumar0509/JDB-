package Factory;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBconn {
		static Connection con;
		static Connection getConn() {
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				con=DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/student","root","nani@3011");
			}catch(Exception e) {
				e.printStackTrace();
			}
			return con;
		}
}
