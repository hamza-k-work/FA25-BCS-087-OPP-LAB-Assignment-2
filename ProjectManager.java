class ProjectManager extends Manager {
    private String projectName;
    private String deadline;

    public ProjectManager(int employeeId, double salary, String department, int teamSize,
                          String projectName, String deadline) {
        super(employeeId, salary, department, teamSize);
        this.projectName = projectName;
        this.deadline = deadline;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Project Name: " + projectName);
        System.out.println("Deadline: " + deadline);
    }

    @Override
    public String toString() {
        return "ProjectManager [Project=" + projectName + ", Deadline=" + deadline + "]";
    }
}