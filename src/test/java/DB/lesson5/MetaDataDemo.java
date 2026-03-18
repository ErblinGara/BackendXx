package DB.lesson5;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

import org.junit.Test;

public class MetaDataDemo {
	
	public static String dbUserName = "user1";
	public static String dbPassword = "Neotech@123";
	
	public static String dbUrl = "jdbc:mysql://147.182.216.34:3306/classicmodels";

		
		@Test
		public void dbMetaData() throws SQLException {
			Connection conn = DriverManager.getConnection(dbUrl, dbUserName, dbPassword);
			
			// Database MetaData: information about the database itself
			DatabaseMetaData dbMetaData = conn.getMetaData();
			
			//print the driver name
			System.out.println(dbMetaData.getDriverName());
			
			// print the driver version
			System.out.println(dbMetaData.getDriverVersion());
			
			//print the db name
			System.out.println(dbMetaData.getDatabaseProductName());
			
			conn.close();
		}
		
		@Test
		public void rsMetaData() throws SQLException {
			Connection conn = DriverManager.getConnection(dbUrl, dbUserName, dbPassword);
			
			
			Statement st = conn.createStatement();
	
			ResultSet rs = st.executeQuery("select * from employees where employeeNumber < 1111");
			
			//now we have the result set, we can create a result set meta data object
			ResultSetMetaData rsMetaData = rs.getMetaData();
			
			//print the number of columns
			System.out.println(rsMetaData.getColumnCount());
			
			// get the name of the first column
			System.out.println(rsMetaData.getColumnName(1));
			
			//get the name of the third column
			System.out.println(rsMetaData.getColumnName(3));
			
			// print all column types
			for (int i = 1; i<= rsMetaData.getColumnCount(); i++) {
				String columnType = rsMetaData.getColumnTypeName(i);
				System.out.println("type of column " + i + " --- >" + columnType);
			}
			
			rs.close();
			st.close();
			
			conn.close();
		}
		
		

	}


