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
class Employee1 extends Person{
	int employeeId;
	double salary;
	Employee1(String name,int age,int employeeId,double salary){
		super(name,age);
		this.employeeId=employeeId;
		this.salary=salary;
	}		
}

class Manager1 extends Employee1{
	String department;
	Manager1(String name,int age,int employeeId,double salary,String department){
		super(name,age,employeeId,salary);
		this.department = department;
		System.out.println("NManager constructor called");
	}
	void display() {
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Employee ID: "+employeeId);
		System.out.println("Salary: "+salary);
		System.out.println("Department: "+department);
	}
}
public class ConstructorChaining {
	public static void main(String[] args) {
		Manager1 m = new Manager1("Mirudhu",19,162,1000000,"CSE");
		m.display();
	}

}
