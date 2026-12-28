package oops;

class Cars {
	String colour="Black";
	int speed=0;
	void accelerate() {
		speed = speed+20;
	}
	void brake() {
		speed=0;
	}
	void display() {
		System.out.println("Colour:"+colour);
		System.out.println("Speed:"+speed);
	}
}
public class Car{
	public static void main(String[] args) {
		Cars c1 = new Cars();
		c1.display();
		c1.brake();
		c1.accelerate();
		
		}
}
