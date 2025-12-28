public final class Student extends Human implements ILearner {
    private String Fav;
    private float grade;
    private final int IDcard;

    private static int idCounter = 1000;

    public Student(String name, int age, boolean isFemale, String Fav, float grade) {
        super(name, age, isFemale);
        this.Fav = Fav;
        this.grade = grade;
        this.IDcard = idCounter++;
    }

    @Override
    public void introduce() {
        System.out.println("Hello, I'm " + name + " a student. My number of Id card is " + IDcard);
    }

    @Override
    public void study() {
        System.out.println(name + " favorite subject is " + Fav);
    }
    @Override
    public void takeExam(String subject) {
        System.out.println(name + " is taking exam in " + subject);
        System.out.println("GPA: " + grade);
    }

    public final void printIDcard() {
        System.out.println("Student ID card: " + IDcard);
    }

    public String getFav() {
        return Fav;
    }

    public void setFav(String Fav) {
        this.Fav = Fav;
    }

    public float getGrade() {
        return grade;
    }

    public void setGrade(float grade) {
        this.grade = grade;
    }


    public void showInfo() {
        super.inf();
        System.out.println("Favorite subject: " + Fav);
        System.out.println("GPA: " + grade);
    }
    }

