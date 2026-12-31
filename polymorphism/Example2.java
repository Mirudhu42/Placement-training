package polymorphism;

class Person{
	void work() {
		System.out.println("Person is doing some work");
	}
}
class Student extends Person{
	void work() {
		System.out.println("Student is studying");
	}
}
class Teacher extends Person{
	void work() {
		System.out.println("Teacher is teaching");
	}
}

public class Example2 {
	public static void main(String[] args) {
		Person p;
		p = new Student();
		p.work();
		p = new Teacher();
		p.work();
	}
}
