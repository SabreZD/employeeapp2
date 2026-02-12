package za.ac.cput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Person p = new Employee("John",23,"Programmer"); // I-SA
        p.showDetails();

        Department dept = new Department("Susan",21,"Manager","IT"); // Has -A
        dept.showDetails();
    }
}