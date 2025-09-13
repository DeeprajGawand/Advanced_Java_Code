package in.sp.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SelectDemo {
	public static void main(String[] args) throws Exception{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db","root","root");
		PreparedStatement ps = con.prepareStatement("Select * from register");
		ResultSet re =ps.executeQuery();
		
		while(re.next()) {
			System.out.println(re.getString("name"));
			System.out.println(re.getString("email"));

		}
		
		re.close();
        ps.close();
        con.close();
	}

}
