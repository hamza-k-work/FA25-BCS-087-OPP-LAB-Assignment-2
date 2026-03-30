public class Demo {
    public static void main(String[] args) {

        // Employee object
        Employee e = new Employee(101, 50000);
        System.out.println("\n--- Employee ---");
        e.work();
        e.display();
        System.out.println(e.toString());

        // Manager object
        Manager m = new Manager(102, 80000, "IT", 10);
        System.out.println("\n--- Manager ---");
        m.work();
        m.display();
        System.out.println(m.toString());

        // Project Manager object
        ProjectManager pm = new ProjectManager(103, 120000, "Software", 15, "AI System", "30 Dec 2026");
        System.out.println("\n--- Project Manager ---");
        pm.work();
        pm.display();
        System.out.println(pm.toString());
    }
}