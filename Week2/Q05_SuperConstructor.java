public class Q05_SuperConstructor {

    static class Animal {
        Animal() {
            System.out.println("Animal created");
        }
    }

    static class Dog extends Animal {
        Dog() {
            super(); // calls Animal constructor
            System.out.println("Dog created");
        }
    }

    public static void main(String[] args) {
        new Dog();
    }
}