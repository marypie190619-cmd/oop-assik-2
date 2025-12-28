import IWorker.IWorker;

public class Employee extends Human implements ILearner, IWorker {
    private String job;
    private float salary;
    private static int empCount = 0;

    public Employee(String name, int age, boolean isFemale, String job, float salary) {
        super(name, age, isFemale);
        this.job = job;
        this.salary = salary;
        empCount++;
    }

    @Override
    public void introduce() {
        System.out.println("Hi! I'm " + name + " working as " + job);
    }

    @Override
    public void study() {
        System.out.println(name + " is learning new skills");
    }

    @Override
    public void takeExam(String subject) {
        System.out.println(name + " is taking professional exam: " + subject);
    }

    @Override
    public void work() {
        System.out.println(name + " is working as " + job);
    }

    @Override
    public void attendMeeting() {
        System.out.println(name + " is attending a team meeting");
    }

    @Override
    public void completeTask(String taskName) {
        System.out.println(name + " completed task: " + taskName);
    }


    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    public static int getempCount() {
        return empCount;
    }

    public void showInfo() {
        super.inf();
        System.out.println("Job: " + job);
        System.out.println("Salary: " + salary);
    }
}
