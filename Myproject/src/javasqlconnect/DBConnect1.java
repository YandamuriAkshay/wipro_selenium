package javasqlconnect;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/task1"; // DB URL
		String username = "root";
		String password = "Akki@963";
		Connection conn = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver"); // Load Driver
		    conn = DriverManager.getConnection(url, username, password);
		    String sql = "insert into users(user, password) values(?, ?)";
		    CallableStatement cs = conn.prepareCall(sql);
		    cs.setString(1, "BABU");
		    cs.setString(2, "908070");
		    cs.execute();
			System.out.println("Record Inserted Successfully !!!");
			// conn.close();
		} catch (ClassNotFoundException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}

}
