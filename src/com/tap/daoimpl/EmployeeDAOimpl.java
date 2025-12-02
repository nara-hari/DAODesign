package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.tap.dao.EmployeeDAO;
import com.tap.models.Employee;

public class EmployeeDAOimpl implements EmployeeDAO {

	
	private String url = "jdbc:mysql://localhost:3306/dao";
	private String username = "root";
	private String password = "Hari@2004";
	
		private static String  INSERT = "INSERT into `employee`(`id`,`name`,`email`,`department`,`salary` ) values(?,?,?,?,?)";
	
	@Override
	public void addEmployee(Employee employee) {
	try {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
	
	Connection con = DriverManager.getConnection(url, username,password);
	
	PreparedStatement pstnt = con.prepareStatement(INSERT);
	
	pstnt.setInt(1, employee.getId());
	pstnt.setString(2, employee.getName());
	pstnt.setString(3, employee.getEmail());
	pstnt.setString(4, employee.getDepartment());
	pstnt.setInt(5, employee.getSalary());
	
	int i = pstnt.executeUpdate();
	System.out.println(i);
	
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}

	
	
	
}
