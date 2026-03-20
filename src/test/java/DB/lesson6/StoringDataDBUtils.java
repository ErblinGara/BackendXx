package DB.lesson6;

import java.util.List;
import java.util.Map;

import org.junit.Test;

import com.neotech.utils.DBUtils;

public class StoringDataDBUtils extends DBUtils {
	
	@Test
	public void getDataFromDB() {
		
		//establish connection
		getConnection();
		
		//Define the query:
		String query = "select employeeNumber, firstName, lastName, email from employees LIMIT 5;";
		
		List<Map<String,String>> employeeList = storeDataFromDb(query);
		
		
		//print employeeData
		System.out.println(employeeList);
		
		
		//close the connection
		closeConnection();
	}

	
	
	@Test
	public void getDataFromDbFull() {
		//Define the query:
		String query = "select employeeNumber, firstName, lastName, email from employees LIMIT 5";
		
		List<Map<String, String>> employeeData = endToEndStroreDataFromDB(query);
		
		System.out.println(employeeData);
	}
	
	
	@Test
	public void getFirstTenCustomersFromDB() {
		String query = "select * from customers LIMIT 10;";
		
		List<Map<String, String>> customerList = endToEndStroreDataFromDB(query);
		
		System.out.println(customerList);
		
		for(Map<String, String> customer : customerList) {
			System.out.println("Customer Number: " + customer.get("customerNumber"));
			System.out.println("Customer Name: " + customer.get("customerName"));
			System.out.println("Customer Phone: " + customer.get("phone"));
			
			System.out.println("--------------------------------------");
		}
	}
}
