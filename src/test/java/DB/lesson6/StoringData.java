package DB.lesson6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.junit.Test;

import com.neotech.utils.ConfigsReader;
import com.neotech.utils.Constants;

public class StoringData {
	
	@Test
	public void getAndStoreData() throws SQLException {
		ConfigsReader.readProperties(Constants.CONFIGURATION_FILEPATH);
		
		Connection conn = DriverManager.getConnection(
													ConfigsReader.getProperty("dbUrl"), 
													ConfigsReader.getProperty("dbUserName"), 
													ConfigsReader.getProperty("dbPassword"));
		
		Statement st = conn.createStatement();
		
		ResultSet rs = st.executeQuery("select employeeNumber, firstName, lastName, email from employees LIMIT 5;");
		
		List<Map<String, String>> employeeList = new ArrayList<>();
		
		Map<String, String> anEmployeeRow;
		
		while(rs.next()) {
			
			// I want a new map for every row of data in the rs
			anEmployeeRow = new LinkedHashMap<>();
			
			anEmployeeRow.put("Employee Number", rs.getString("employeeNumber"));
			anEmployeeRow.put("First Name", rs.getString("firstName"));
			anEmployeeRow.put("Last Name", rs.getString("lastName"));
			anEmployeeRow.put("Email", rs.getString("email"));
			
			employeeList.add(anEmployeeRow);
			
		}
		
		System.out.println(employeeList);
		
		
		rs.close();
		st.close();
		conn.close();
		
	}
	
	
		
		@Test
		public void getAndStoreDataEnhanced() throws SQLException {
			ConfigsReader.readProperties(Constants.CONFIGURATION_FILEPATH);
			
			Connection conn = DriverManager.getConnection(
														ConfigsReader.getProperty("dbUrl"), 
														ConfigsReader.getProperty("dbUserName"), 
														ConfigsReader.getProperty("dbPassword"));
			
			Statement st = conn.createStatement();
			
			ResultSet rs = st.executeQuery("select employeeNumber, firstName, lastName, email from employees LIMIT 5;");
			
			List<Map<String, String>> employeeList = new ArrayList<>();
			
			Map<String, String> anEmployeeRow;
			
			ResultSetMetaData rsMetaData = rs.getMetaData();
			
			int columnCount = rsMetaData.getColumnCount();
			
			while(rs.next()) {
				
				anEmployeeRow = new LinkedHashMap<>();
				
				for (int i = 1; i <= columnCount; i++) {
					String columnName = rsMetaData.getColumnName(i);
					String columnValue = rs.getString(i);
					
					anEmployeeRow.put(columnName, columnValue);
				}
				
				employeeList.add(anEmployeeRow);
			}
			
			//print the employee data
			System.out.println("----------------------");
			System.out.println(employeeList);
			
			rs.close();
			st.close();
			conn.close();
		
	}

}
