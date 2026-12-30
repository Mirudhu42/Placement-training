package oops;
class Studentt{
	private int rollno;
	private String name;
	public void setData(int r,String n) {
		rollno=r;
		name=n;
	}
	public void display() {
		System.out.println("Roll No:"+rollno);
		System.out.println("Name:"+name);
	}
}
public class SetData {
	public static void main(String[] args) {
		Studentt s = new Studentt();
		s.setData(101,"Anu");
		s.display();
	}
  
}
