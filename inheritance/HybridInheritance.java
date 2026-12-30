package inheritance;
class Animal{
	void eat() {
		System.out.println("Animal is eating");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("Dog barks");
	}
}
class Cat1 extends Animal{
	void meow() {
		System.out.println("Cat can meow");
	}
}
class Puppy1 extends Dog{
	void weeps() {
		System.out.println("Puppy weeps");
	}
}
public class HybridInheritance {
	public static void main(String[] args) {
		Cat1 c1 = new Cat1();
		c1.meow();
		c1.eat();
		Puppy1 p1 = new Puppy1();
		p1.weeps();
		p1.eat();
	}
}
