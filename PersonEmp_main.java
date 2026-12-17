package personEmployee;

import java.util.Scanner;

public class PersonEmp_main {
	public static void main(String[] args) {
		Connect c = new Connect();
		Employee emp = new Employee();

		Scanner sc = new Scanner(System.in);
		int choice = 0;

		while (choice != 6) {
			System.out.println("\n----- Employee MANAGEMENT SYSTEM -----");

			System.out.println("1. Insert Employee");
			System.out.println("2. Display All Employees");
			System.out.println("3. Update Employee");
			System.out.println("4. Delete Employee");
			System.out.println("5. Search Employee");
			System.out.println("6. Exit");

			System.out.println("Enter Your Choice: ");
			choice = sc.nextInt();

			switch (choice) {

			case 1:

				emp.acceptData();
				c.insertEmployee(emp);
				break;

			case 2:
				c.getAllEmployee();
				break;

			case 3:
				emp.acceptData();
				c.updateStudent(emp);
				break;

			case 4:
				System.out.println("Enter ID");
				int n = sc.nextInt();
				c.deleteStudent(n);
				break;

			case 5:
				System.out.println("Enter ID");
				int s = sc.nextInt();
				c.searchEmployee(s);
				break;

			case 6:
				System.out.println("Thank You!");
				break;

			default:
				System.out.println("Invalid Choice!");
			}
		}
		sc.close();
	}
}
