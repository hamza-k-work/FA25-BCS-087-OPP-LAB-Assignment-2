class Manager extends Employee {
    protected String department;
    protected int teamSize;

    public Manager(int employeeId, double salary, String department, int teamSize) {
        super(employeeId, salary);
        this.department = department;
        this.teamSize = teamSize;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Department: " + department);
        System.out.println("Team Size: " + teamSize);
    }

    @Override
    public String toString() {
        return "Manager [Department=" + department + ", Team Size=" + teamSize + "]";
    }
}