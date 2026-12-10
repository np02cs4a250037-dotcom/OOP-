public class Q04_HybridInheritance {

    interface Flyable {
        void fly();
    }

    static class Animal {
        void eat() {
            System.out.println("Animal is eating");
        }
    }

    static class Bird implements Flyable {
        public void fly() {
            System.out.println("Bird is flying");
        }
    }

    static class Eagle extends Animal implements Flyable {
        public void fly() {
            System.out.println("Eagle is flying high");
        }
    }

    public static void main(String[] args) {
        Eagle eagle = new Eagle();
        eagle.eat();
        eagle.fly();
    }
}