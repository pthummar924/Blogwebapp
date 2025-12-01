package helper;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionProvider {
	private static String URL = "jdbc:mysql://localhost:3306/blogmaker";
	private static String DATABASE_USERNAME = "root";
	private static String DATABASE_PASSWORD = "pct@#_123";
	
	public static Connection getConnection() 
			throws SQLException, ClassNotFoundException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn = DriverManager.getConnection
				(URL, DATABASE_USERNAME, DATABASE_PASSWORD);
		return conn;
	}
}
