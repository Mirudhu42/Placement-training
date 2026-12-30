package inheritance;
class Person{
	String name;
	int age;
	Person(String name,int age){
		this.name=name;
		this.age=age;
		System.out.println("Person constructor called");
	}
}
class Employee extends Person{
	int employeeId;
	double salary;
	Employee(String name,int age,int employeeId,double salary){
		super(name.age);
		this.employeeId=employeeTd;
		this.salary=salary;
		System.out.println("Employee Constructor Called");
	}
	
}
class Manager extends Employee{
	String department;
	Manager(String name,int age,int employeeId,double salary, String department){
		super(name,age,employeeId,salary);
		this.department=department;
		System.out.println("Manager constrctor called");
	}
	void display() {
		
	}
}
public class InheritanceFully {
	public static void main(String[] args) {
		Manager m = new Manager()
	}
}
