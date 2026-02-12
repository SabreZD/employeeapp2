package za.ac.cput;

public class Department {
    private String deptName;
    private Employee manager;

    public Department(String pname, int age, String jobTitle, String deptName){
        this.deptName = deptName;
        this.manager = new Employee(pname,age,jobTitle);
    }

    public void showDetails(){
        System.out.println("Department: "+deptName);
        manager.showDetails();
    }

}
