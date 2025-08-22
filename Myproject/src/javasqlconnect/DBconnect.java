package javasqlconnect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBconnect {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/task1"; // DB URL
		String username = "root";
		String password = "Akki@963";
		Connection conn = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver"); // Load Driver
		    conn = DriverManager.getConnection(url, username, password);
			System.out.println("Connected to DB!");
			// conn.close();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		try {
			String sql ="INSERT INTO users(user, password) Values (?,?)";
			PreparedStatement stmt = conn.prepareStatement(sql);
			stmt.setString(1, "don");
			stmt.setString(2, "9999");
			stmt.executeUpdate();
			System.out.println("Record Inserted Successfully");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		
		try {
			String sql = "SELECT * FROM USERS";
			PreparedStatement stmt = conn.prepareStatement(sql);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("id");
				String user = rs.getString("user");
				String password1 = rs.getString("password");
				System.out.println(id + " " + user + " " + password1);
			}
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		try {
			String sql ="UPDATE users SET user = ?, password = ? WHERE id = ?";
			PreparedStatement stmt = conn.prepareStatement(sql);
			stmt.setString(1, "Lasya");
			stmt.setString(2, "000000");
			stmt.setInt(3, 7);
			stmt.executeUpdate();
			System.out.println("Record Inserted Successfully");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		try {
			String sql = "DELETE from users where id = ?";
			PreparedStatement stmt = conn.prepareStatement(sql);
			stmt.setInt(1, 12);
			stmt.executeUpdate();
			System.out.println("Record Deleted Successfully !!!");
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
	}

}
