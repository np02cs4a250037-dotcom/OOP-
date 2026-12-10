class Person {
    void displayInfo() { System.out.println("Person: general information"); }
}
class Employee extends Person {
    void displayRole() { System.out.println("Employee: Software Developer"); }
}
class Manager extends Employee {
    void displayDepartment() { System.out.println("Manager: Engineering Department"); }
}
public class Q02_MultilevelInheritance {
    public static void main(String[] args) {
        Manager m = new Manager();
        m.displayInfo();
        m.displayRole();
        m.displayDepartment();
    }
}
