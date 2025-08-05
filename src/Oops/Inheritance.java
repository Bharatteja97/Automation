package Oops;
class Animal{
	void eat() {
		System.out.println("animal is eat");
	}
}
	class Dog extends Animal{
		void bark() {
			System.out.println("dog is bark");
		}
	}
   

public class Inheritance {
	public static void main(String[] args) {
		Dog obj =new Dog();
		obj.eat();
		obj.bark();
		
	}
	

}
