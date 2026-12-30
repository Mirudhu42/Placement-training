package oops;

class Studenttt{
	private int age;
	public void setAge(int age) {
		this.age=age;
	}
	public int getAge() {
		return age;
	}
}

public class GetterAndSetter {
	public static void main(String[] args) {
		Studenttt s = new Studenttt();
		s.setAge(22);
		System.out.println(s.getAge());
	}
	
}
