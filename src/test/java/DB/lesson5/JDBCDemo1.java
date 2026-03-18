package DB.lesson5;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JDBCDemo1 {
	
	public static String dbUserName = "user1";
	public static String dbPassword = "Neotech@123";
	
	public static String dbUrl = "jdbc:mysql://147.182.216.34:3306/LibraryMgmt";

	public static void main(String[] args) throws SQLException {
		
		/*
		 * HostName: 147.182.216.34:3306
		 * Port: 3306
		 * DB Name: LibraryMgmt
		 * UserName: user1
		 * Password: Neotech@123
		 */
		
		// 1) create a connection object
		Connection conn = DriverManager.getConnection(dbUrl, dbUserName, dbPassword);
		
		System.out.println("db connection is successful!!!");
		
		// 2) create a statement
		Statement st = conn.createStatement();
		
		// 3) execute the statement 
		ResultSet rs = st.executeQuery("select * from bookcategory");
		
		List<String> categoryNames = new ArrayList<>();
		
		
		while(rs.next()) {
			String bookCategoryName = rs.getString("BookCategoryName");
			categoryNames.add(bookCategoryName);
		}
		
		System.out.println(categoryNames);
		
		// task: loop over the array list and print all category names in a new line
		for (String name : categoryNames) {
			System.out.print(name + " ");
		}
		
		
		
		// close the connection and other objects
		rs.close();
		st.close();
		conn.close();
		
		
		
		
	}

}
