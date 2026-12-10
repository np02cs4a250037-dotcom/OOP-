interface A {
    default void show() { System.out.println("show() from A"); }
}
interface B {
    default void show() { System.out.println("show() from B"); }
}
class C implements A, B {
    @Override
    public void show() {
        A.super.show(); // resolve conflict by choosing A's version
        B.super.show(); // ...and B's version
        System.out.println("show() from C");
    }
}
public class Q12_DefaultMethodConflict {
    public static void main(String[] args) {
        new C().show();
    }
}
