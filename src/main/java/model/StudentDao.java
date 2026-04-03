package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

public class StudentDao {

	private final String DRIVER = "com.mysql.cj.jdbc.Driver";
	private final String URL = "jdbc:mysql://localhost:3306/servlet2";
	private final String USERNAME = "root";
	private final String PASSWORD = "root";

	public Connection getConnection() {
		Connection con = null;

		try {
			Class.forName(DRIVER);
			con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}

		return con;
	}

	public List<Student> getAll() {
		List<Student> list = new LinkedList<>();
		try (Connection con = getConnection(); PreparedStatement pst = con.prepareStatement("select * from student");) {

			ResultSet rs = pst.executeQuery();
			while(rs.next()) {
				list.add(new Student(rs.getInt("id"), rs.getString("name"), rs.getInt("age"), rs.getInt("rollno")));
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list;
	}
}
