class Employee {
    protected int employeeId;
    protected double salary;

    public Employee(int employeeId, double salary) {
        this.employeeId = employeeId;
        this.salary = salary;
    }

    public void work() {
        System.out.println("Employee is working");
    }

    public void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
    }

    @Override
    public String toString() {
        return "Employee [ID=" + employeeId + ", Salary=" + salary + "]";
    }
}