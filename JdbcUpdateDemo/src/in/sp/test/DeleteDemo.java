package in.sp.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeleteDemo {
	public static void main(String[] args) throws Exception{
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db","root","root");
		PreparedStatement pr = con.prepareStatement("delete from register where name ='deepraj'");
		int i = pr.executeUpdate();
		if (i>0) {
			System.out.println("sucess");
		}else {
			System.out.println("failed");
		}
	
		
		
		

	}

}
