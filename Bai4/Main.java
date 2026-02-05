package Bai4;

class Animal {
    public void sound() {
        System.out.println("Animal sound");
    }
}
class Dog extends Animal {
    public void sound() {
        System.out.println("Gau Gau");
    }

    public void run() {
        System.out.println("Dog is running");
    }
}
public class Main {
    public static void main(String[] args) {
        Animal animal = new Dog(); 
        animal.sound();
        if (animal instanceof Dog) {
            Dog d = (Dog) animal;
            d.run();
        }
    }
}