package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBUtil {
	
	public static boolean checkUserExists(String username) {
		boolean status = false;
		
		try {
			Connection conn = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/qa_practice",
					"root",
					"gokul123"
					);
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(
					"SELECT * FROM users where username='"+username+"'"
					);
			if(rs.next()) {
				status = true;
			}
			conn.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return status;
	}
}
