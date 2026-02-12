package za.ac.cput;

public class EmployeeImpl {
    public static void main (String [] args){
        Employee employee = new Employee.Builder(1, "Alice")
                .department("Engineering")
                .designation("Senior Engineer")
                .salary(120000)
                .email("alice@company.com")
                .build();
        System.out.println(employee);

    }
}
