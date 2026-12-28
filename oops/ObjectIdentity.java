package oops;
class Student{
	int id=01;
	String name="anu";
}

public class ObjectIdentity {
	public static void main(String[] args) {
		Student s1 = new Student();
		Student s2 = new Student();
			s1.id=101;
			s1.name="Arun";
			s2.id=101;
			s2.name="Arun";
			System.out.println(s1==s2);//Both are not equal because both refers to different classes
	
	}

}
