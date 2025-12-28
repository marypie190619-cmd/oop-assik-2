import IWorker.IWorker;

import java.util.Scanner;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student studentAsStudent = new Student("Sabina", 19, true, "Algebra", 3.9f);
        Human studentAsHuman = new Student("David", 20, false, "Programming", 3.7f);
        ILearner studentAsILearner = new Student("Liza", 18, true, "Physics", 3.8f);

        Employee employeeAsEmployee = new Employee("Aliya", 28, true, "Teacher", 300000);
        Human employeeAsHuman = new Employee("Alibek", 30, false, "Manager", 200000);
        ILearner employeeAsILearner = new Employee("Kristina", 25, true, "Designer", 350000);
        IWorker employeeAsIWorker = new Employee("Dauren", 40, false, "Programmer", 450000);



        System.out.println("-- Student methods --");

        System.out.println("\n1. Student as Student:");
        studentAsStudent.introduce();
        studentAsStudent.study();
        studentAsStudent.takeExam("Algebra");
        studentAsStudent.showInfo();
        studentAsStudent.printIDcard();

        System.out.println("\n2. Student as Human:");
        studentAsHuman.introduce();
        studentAsHuman.inf();

        System.out.println("\n3. Student as ILearner:");
        studentAsILearner.study();
        studentAsILearner.takeExam("Sociology");

        System.out.println("\n-- Employee methods --");

        System.out.println("\n4. Employee as Employee:");
        employeeAsEmployee.introduce();
        employeeAsEmployee.work();
        employeeAsEmployee.study();
        employeeAsEmployee.attendMeeting();
        employeeAsEmployee.takeExam("Programming");
        employeeAsEmployee.completeTask("Project");
        employeeAsEmployee.showInfo();

        System.out.println("\n5. Employee as Human:");
        employeeAsHuman.introduce();
        employeeAsHuman.inf();

        System.out.println("\n6. Employee as ILearner:");
        employeeAsILearner.study();
        employeeAsILearner.takeExam("Design");

        System.out.println("\n7. Employee as IWorker:");
        employeeAsIWorker.work();
        employeeAsIWorker.attendMeeting();
        employeeAsIWorker.completeTask("System Update");

        System.out.println("\n-- User input --");

        System.out.print("\nEnter employee name: ");
        String empName = sc.nextLine();

        System.out.print("Enter employee age: ");
        int empAge = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter employee job: ");
        String empJob = sc.nextLine();

        System.out.print("Enter employee salary: ");
        float empSalary = sc.nextFloat();
        sc.nextLine();

        Employee userEmployee = new Employee(empName, empAge, true, empJob, empSalary);

        System.out.println("\n-- Users Employee --");
        userEmployee.introduce();
        userEmployee.work();
        userEmployee.showInfo();


        System.out.println("\n-- Update --");
        userEmployee.setSalary(userEmployee.getSalary() + 600);
        studentAsStudent.setFav("Programming");

        System.out.println("After salary raise:");
        userEmployee.showInfo();

        System.out.println("\nAfter changing favorite subject:");
        studentAsStudent.showInfo();

        System.out.println("\n-- Final --");
        System.out.println("Total employees created: " + Employee.getempCount());

        sc.close();
    }
