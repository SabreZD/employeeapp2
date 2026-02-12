package za.ac.cput;

public class Employee extends Person{
    private String jobTitle;

    public Employee(String name, int age, String jobTitle) {
        super(name, age);
        this.jobTitle = jobTitle;
    }

    public void showDetails(){
        System.out.println("Person:"+getName()+", age:"+getAge() + ", jobTitle:"+jobTitle);
    }
}
