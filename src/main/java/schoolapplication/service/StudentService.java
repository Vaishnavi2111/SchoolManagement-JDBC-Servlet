package schoolapplication.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import schoolapplication.entity.Student;

public class StudentService {
	
	private static String url = "jdbc:postgresql://localhost:5432/sch";
	private static String user = "postgres";
	private static String pswd = "123";
	private static Connection connection;
	
	//Establish Connection to Database
	static {
		try {
			Class.forName("org.postgresql.Driver");
			
			connection = DriverManager.getConnection(url, user, pswd);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	//Saving Data in Database
	public int save(Student student) {
		
		int res = 0;
		
		String sql = "INSERT into student values(?, ? , ?)";
		
		try {
			
			PreparedStatement pstm = connection.prepareStatement(sql);
			
			pstm.setInt(1, student.getId());
			pstm.setString(2, student.getName());
			pstm.setInt(3, student.getAge());
			
			res = pstm.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return res;
	}
	
	//Fetching data from Database
	public List<Student> fetchAll() {
		List<Student> list = new ArrayList<Student>();
		String sql = "SELECT * from student";
		
		try {
			Statement stm = connection.createStatement();
			ResultSet rs = stm.executeQuery(sql);
			while (rs.next()) {
				int id = rs.getInt(1);
				String name = rs.getString(2);
				int age = rs.getInt(3);
				
				Student student = new Student(id, name, age);
				list.add(student);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}
	
	//Updating Data in Database
	public int update(Student student) {
		int res = 0;
		
		String sql = "UPDATE student set name = ?, age = ? where id = ?";
		
		try {
			
			PreparedStatement pstm = connection.prepareStatement(sql);
			pstm.setString(1, student.getName());
			pstm.setInt(2, student.getAge());
			pstm.setInt(3, student.getId());
			
			res = pstm.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return res;
	}
	
	//Deleting Record from Table
		public int delete(int id) {
			int res = 0;
			String sql = "DELETE from student where id = ?";
			
			try {
				PreparedStatement pstm = connection.prepareStatement(sql);
				pstm.setInt(1, id);
				res = pstm.executeUpdate();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			return res;
		}
		
}
