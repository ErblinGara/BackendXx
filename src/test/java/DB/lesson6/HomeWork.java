package DB.lesson6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import org.junit.Test;

public class HomeWork {
	
	/*
	 * Homework 1: 
        
        Connect to classicmodels database
        Execute a query to get all information of customer with id 124
        Get the resultset metadata
        Print the number of columns
        Get all the column names and store them in an arraylist
        Print the Arraylist
	 */
	
	public static String dbUserName = "user1";
	public static String dbPassword = "Neotech@123";
	
	public static String dbUrl = "jdbc:mysql://147.182.216.34:3306/classicmodels";

	@Test
	public void rsMetaData() throws SQLException {
		
		//connect to the database
		Connection conn = DriverManager.getConnection(dbUrl, dbUserName, dbPassword);
		
		//create a statement object
		Statement st = conn.createStatement();
		
		//execute the query
		ResultSet rs = st.executeQuery("select * from customers where customerNumber = 124;");
		
		//where can i get the metaData?
		ResultSetMetaData rsMetaData = rs.getMetaData();
		
		//how can i get the number of columns
		int columnCount = rsMetaData.getColumnCount();
		System.out.println(" The number of solumns is: " + columnCount);
		
		ArrayList<String> columnNames = new ArrayList<>();
		
		for (int i = 1; i <= columnCount; i++) {
			columnNames.add(rsMetaData.getColumnName(i));
		}
		
		//Print the ArrayList
		System.out.println("Column Names: " + columnNames);
		
		
		//Lets print the customer name and phone number
		
		// move the cursor to the first row(in this case the only row)
		rs.next();
		System.out.println("Customer Name: " + rs.getString("customerName"));
		System.out.println("Phone Number: " + rs.getString("phone"));
		
		
		//close all resource
		rs.close();
		st.close();
		conn.close();
		
		
	}
	
}
