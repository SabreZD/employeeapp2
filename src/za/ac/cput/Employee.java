package za.ac.cput;

import java.util.StringJoiner;

public class Employee {


    private final int id;
    private final String name;
    private final String department;
    private final String designation;
    private final double salary;
    private final String email;


    private Employee(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.department = builder.department;
        this.designation = builder.designation;
        this.salary = builder.salary;
        this.email = builder.email;
    }

    @Override
    public String toString() {
        StringJoiner joiner = new StringJoiner(", ", "Employee{", "}");

        joiner.add("id=" + id);
        joiner.add("name='" + name + "'");

        if (department != null) {
            joiner.add("department='" + department + "'");
        }
        if (designation != null) {
            joiner.add("designation='" + designation + "'");
        }
        if (email != null) {
            joiner.add("email='" + email + "'");
        }
        if (salary > 0) {
            joiner.add("salary=" + salary);
        }

        return joiner.toString();
    }


    public static class Builder {


        private final int id;
        private final String name;


        private String department;
        private String designation;
        private double salary;
        private String email;

        public Builder(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public Builder department(String department) {
            this.department = department;
            return this;
        }

        public Builder designation(String designation) {
            this.designation = designation;
            return this;
        }

        public Builder salary(double salary) {
            this.salary = salary;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Employee build() {
            return new Employee(this);
        }
    }
}
