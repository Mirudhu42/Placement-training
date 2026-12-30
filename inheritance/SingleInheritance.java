package inheritance;
/*class Parent{
	//variable(properties)
	//methods(behaviour)
}
class Child extends Parent{
	//variable
	//methods
}*/
class Animal{
	void eat() {
		System.out.println("Animal is eating");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("Dog is barking");
	}
}

public class SingleInheritance {
	public static void main(String[] args) {
		Dog d = new Dog();
		d.eat();
		d.bark();
	}
}
