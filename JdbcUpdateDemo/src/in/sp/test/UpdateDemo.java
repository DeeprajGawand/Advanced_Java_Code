package in.sp.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateDemo {
	public static void main(String[] args) throws Exception {
		String city1 = "pune";
		String name1 ="deepraj";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db", "root", "root");
		PreparedStatement ps = con.prepareStatement("update register set city =? where name=?");
		ps.setString(1, city1);
		ps.setString(2, name1);
		int i = ps.executeUpdate();
		
		if (i>0) {
			System.out.println("sucess");
		}else {
			System.out.println("failed");
		}
	
		

	}

}
