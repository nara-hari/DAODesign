import java.util.Scanner;

import com.tap.daoimpl.EmployeeDAOimpl;
import com.tap.models.Employee;

public class Launch {

	public static void main(String[] args) {

		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the id");
		int id = scan.nextInt();
		
		System.out.println("Enter the name");
		String name = scan.next();
		
		System.out.println("Enter the email");
		String email = scan.next();
		
		System.out.println("Enter the department");
		String department = scan.next();
		
		System.out.println("Enter the salary");
		int salary = scan.nextInt();
		
		
		Employee e= new Employee(id, name, email, department, salary);
		
		EmployeeDAOimpl daoImpl= new EmployeeDAOimpl();
		daoImpl.addEmployee(e);
	}

}
