package personEmployee;

import java.util.Scanner;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Employee extends Person {
	private int id;
	private String position;
	private double salary;
	private static Scanner sc=new Scanner(System.in);
	
	public void acceptData() {
		System.out.println("Enter Employee ID: ");
		setId(sc.nextInt());
		sc.nextLine();
		System.out.println("Enter Employee Name: ");
		setName(sc.nextLine());
		System.out.println("Enter Employee Position: ");
		setPosition(sc.nextLine());
		System.out.println("Enter Salary: ");
		setSalary(sc.nextDouble());
		sc.nextLine();
		System.out.println("Enter Address: ");
		setAddress(sc.nextLine());
	}
}
