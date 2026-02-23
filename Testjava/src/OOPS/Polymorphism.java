package OOPS;



	
	// Parent class
	class Animal {
	    void sound() {
	        System.out.println("Animals make different sounds");
	    }
	}

	// Child class 1
	class Dog extends Animal {
	    void sound() {
	        System.out.println("Dog barks");
	    }
	}

	// Child class 2
	class Cat extends Animal {
	    void sound() {
	        System.out.println("Cat meows");
	    }
	}

	// Main class
	public class Polymorphism {
	    public static void main(String[] args) {
	        Animal a; // reference of parent class

	        a = new Dog();  // object of Dog
	        a.sound();      // calls Dog's sound()

	        a = new Cat();  // object of Cat
	        a.sound();      // calls Cat's sound()
	    }
	}













