package personEmployee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Connect {
	private static String driverClass = "com.mysql.cj.jdbc.Driver";
	private static String databaseUrl = "jdbc:mySQL://localhost:3306/";
	private static String databaseName = "jayesh_base";
	private static String databaseUsername = "root";
	private static String databasePass = "Jay@1244";
	private static Connection connection = null;
	private static Statement statement = null;
	private static ResultSet resultSet = null;
	private static PreparedStatement preparedStatement = null;

	private void openConnection() {
		try {
			Class.forName(driverClass);
			connection = DriverManager.getConnection(databaseUrl + databaseName, databaseUsername, databasePass);

		} catch (SQLException e) {
			System.out.println(e);
		} catch (ClassNotFoundException e) {
			System.out.println(e);
		}
	}

	public void getAllEmployee() {
		String query = "select * from employee1";
		try {
			openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(query);
			while (resultSet.next()) {
				System.out.println("===================");
				System.out.println("ID: " + resultSet.getInt(1));
				System.out.println("Name: " + resultSet.getString(2));
				System.out.println("Position: " + resultSet.getString(3));
				System.out.println("Salary: " + resultSet.getDouble(4));
				System.out.println("Address: " + resultSet.getString(5));
			}
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}

	private void closeConnection() {
		try {
			if (statement != null)
				statement.close();
			if (connection != null)
				connection.close();
			if (resultSet != null)
				resultSet.close();
		} catch (SQLException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		}
	}

	public void insertEmployee(Employee emp) {
		String query = "insert into employee1 values(?,?,?,?,?)";
		try {
			openConnection();
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setInt(1, emp.getId());
			preparedStatement.setString(2, emp.getName());
			preparedStatement.setString(3, emp.getPosition());
			preparedStatement.setDouble(4, emp.getSalary());
			preparedStatement.setString(5, emp.getAddress());
			int row = preparedStatement.executeUpdate();
			if (row > 0)
				System.out.println("Employee Data Inserted...");
			else
				System.out.println("Employee Data Not Inserted...");
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}

	public void updateStudent(Employee emp) {
		String query = "update employee1 set name=?, Position=?, Salary=?, Address=? where id=?";
		try {
			openConnection();
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setString(1, emp.getName());
			preparedStatement.setString(2, emp.getPosition());
			preparedStatement.setDouble(3, emp.getSalary());
			preparedStatement.setString(4, emp.getAddress());
			preparedStatement.setInt(5, emp.getId());
			int row = preparedStatement.executeUpdate();
			if (row > 0)
				System.out.println("Employee Data Updated...");
			else
				System.out.println("Employee Data Not Updated...");
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}

	public void deleteStudent(int id) {
		String query = "delete from Employee1 where id=?";
		try {
			openConnection();
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setInt(1, id);
			int row = preparedStatement.executeUpdate();
			if (row > 0)
				System.out.println("Employee Data Deleted...");
			else
				System.out.println("Employee Data Not Deleted...");
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}

	public void searchEmployee(int id) {
		String query = "select * from employee1 where id=?";
		try {
			openConnection();
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setInt(1, id);
			resultSet = preparedStatement.executeQuery();

			if (resultSet.next()) {
				System.out.println("===================");
				System.out.println("ID: " + resultSet.getInt(1));
				System.out.println("Name: " + resultSet.getString(2));
				System.out.println("Position: " + resultSet.getString(3));
				System.out.println("Salary: " + resultSet.getDouble(4));
				System.out.println("Address: " + resultSet.getString(5));
			} else {
				System.out.println("Employee Not Found...");
			}
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}
}
