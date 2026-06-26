package com.anandi;

class Animal{
	public Animal() {
		System.out.println("Animal Created");
	}
}
class Dog extends Animal
{
	public Dog() {
		{
			System.out.println("Dog Created");
		}
	}
}
public class Pet {
	public static void main(String[] args) {
		Dog d = new Dog();
	}

}
