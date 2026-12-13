package com.inter.corejava;


// OOPS - Class and Object
class Dog {

	String dogName;

	public void bark() {
		System.out.println(dogName + " is barking");
	}
}

public class Program1 {

	public static void main(String[] args) {
		System.out.println("Welcome to Interview Preparation");
		System.out.println("Class and Object\n");

		Dog dog = new Dog();

//		dog.bark();
		dog.dogName = "Jimmy";
		dog.bark();

	}

}
