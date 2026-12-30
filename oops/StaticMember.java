package oops;
class Student3{
	static String college="kite";
	static void displayCollege() {
		System.out.println(college);
	}
	static int roll=101;
	static void display() {
		System.out.println(roll);
	}
}

public class StaticMember {
	public static void main(String[] args) {
		System.out.println(Student3.college);
		Student3.displayCollege();
		Student3.display();
	}
}
