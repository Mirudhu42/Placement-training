package oops;
class Students{
	int id;
	String name;
	Students(int i,String n){
		id=i;
		name=n;
	}
	void display() {
		System.out.println("ID:"+id);
		System.out.println("Name:"+name);
	}
}

public class ParameterisedConstructor {
	public static void main(String[] args) {
		Students s1 = new Students(101,"Arun");
		Students s2 = new Students(102,"Priya");
		Students s3 = new Students(103,"Anu");
		s1.display();
		s2.display();
		s3.display();
	}
}
