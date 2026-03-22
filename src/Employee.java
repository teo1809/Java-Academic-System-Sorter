public class Employee extends Person implements Comparable<Employee>{
    double salary;
    Employee(String name, String address, int age, double salary) {
        super(name, address, age);
        this.salary=salary;
    }

    @Override
    public int compareTo(Employee o) {
        return Double.compare(this.salary,o.salary);
    }
}
