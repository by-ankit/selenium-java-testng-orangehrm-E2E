package utilities;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class DBConnection {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/orangehrm";
    private static final String DB_USER_NAME = "root";
    private static final String DB_PASSWORD = "";

    public static Connection getConnection() {
        try {
            System.out.println("Starting thr DB Connection....");
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER_NAME, DB_PASSWORD);
            System.out.println("DB Connection successfully....");
            return conn;
        } catch (SQLException e) {
            System.out.println("Error while establishing the connection...");
            e.printStackTrace();
            return null;
        }
    }
    //get the employee details from the DB and stored in to the map
    public static Map<String, String> getEmployeeDetails(String employee_id) throws SQLException {
        String query = "SELECT emp_firstname,emp_middlename,emp_lastname FROM hs_hr_employee WHERE employee_id ="+employee_id;

        Map<String, String> employeeDetails = new HashMap<>();

        try (Connection conn = getConnection(); Statement statement = conn.createStatement(); ResultSet rs = statement.executeQuery(query)) {
            System.out.println(" Executing query : " + query);
            if (rs.next()) {
                String firstName = rs.getString("emp_firstname");
                String middleName = rs.getString("emp_middle_name");
                String lastName = rs.getString("emp_lastname");
                //storing into a map
                employeeDetails.put("firstname", firstName);
                employeeDetails.put("middleName", middleName!=null?middleName:"");
                employeeDetails.put("lastname", lastName);
                System.out.println("Query executed successfully....");
                System.out.println("Employee data fetched....");
            } else {
                System.out.println("Employee not found....");
            }
        }
        return employeeDetails;
    }
}