package oops;
//Constructor can be created only when object is created
class Student{
	int id;
	String name;
	Student(){
		id=101;
		name="Arun";
	}
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
}
public class Constructor {
	public static void main(String[] args) {
		Student s1=new Student();
		s1.display();
	}
}
