import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBUtil {
	private static final String URL = "jdbc:mysql://localhost:3306/companyDB?useSSL=false&serverTimezone=UTC";
	private static final String USER = "root";
	private static final String PASSWORD = "Root@123#";

	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("MySQL JDBC Driver Registered!");
		} catch (ClassNotFoundException e) {
			System.err.println("Error loading MySQL JDBC Driver");
			e.printStackTrace();
		}
	}

	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}

	// Close ResultSet, PreparedStatement, Connection safely
	public static void close(ResultSet rs, PreparedStatement ps, Connection conn) 
	{
		if (rs != null) {
			try { rs.close(); } 
			catch (SQLException e) { e.printStackTrace(); }
		}
		if (ps != null) {
			try { ps.close(); } 
			catch (SQLException e) { e.printStackTrace(); }
		}
		if (conn != null) {
			try { conn.close(); } 
			catch (SQLException e) { e.printStackTrace(); }
		}
	}
}
