package com.neotech.utils;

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

public class DBUtils {

	private static Connection conn;
	private static Statement st;
	private static ResultSet rs;

	
	/**
	 * This method will read the configuration properties from local 
	 * configuration.properties file and then initialize a connection object
	 * 
	 */
	public static void getConnection() {

		ConfigsReader.readProperties(Constants.CONFIGURATION_FILEPATH);

		try {
			conn = DriverManager.getConnection(ConfigsReader.getProperty("dbUrl"),
					ConfigsReader.getProperty("dbUserName"), ConfigsReader.getProperty("dbPassword"));
		} catch (SQLException e) {
			System.out.println("Error while establishing the connection to database;");
			e.printStackTrace();
		}
	}

	
	
	/**
	 * This method will execute the attached query and return the ResultSet as a List<Map<String, String>>.
	 * It requires an initialized Connection object --- call getConnection() before you send a query.
	 * 
	 * @param query
	 * @return
	 */
	public static List<Map<String, String>> storeDataFromDb(String query) {

		try {
			st = conn.createStatement();
			rs = st.executeQuery(query);

			ResultSetMetaData rsMetaData = rs.getMetaData();
			int columnCount = rsMetaData.getColumnCount();

			List<Map<String, String>> toReturn = new ArrayList<>();
			Map<String, String> map;

			while (rs.next()) {
				map = new LinkedHashMap<>();

				for (int i = 1; i <= columnCount; i++) {
					String columnName = rsMetaData.getColumnName(i);
					String columnValue = rs.getString(i);

					map.put(columnName, columnValue);

				}

				toReturn.add(map);
			}

			return toReturn;

		} catch (SQLException e) {

			e.printStackTrace();
			return null;
		}

	}
	
	
	public static void closeConnection() {
		try {
			
			if (conn != null) {
				conn.close();
			}
			
			if (rs != null) {
				rs.close();
			}
			
			if (st != null) {
				st.close();
			}
		} catch (Exception e) {
		
		System.out.println("Error while closing the connection");
		e.printStackTrace();
		}
		
		
	}
	
	
	/**
	 * This method will handle the end-to-end data storage from DB to List<Map<String, String>>.
	 * It will call getConnection(), storeDataFromDb(String query), and the also closeConnection().
	 * 
	 * @param query
	 * @return
	 */
	public static List<Map<String,String>> endToEndStroreDataFromDB(String query) {
		getConnection();
		
		List<Map<String, String>> data = storeDataFromDb(query);
		
		closeConnection();
		
		return data;
	}
		
	

}
