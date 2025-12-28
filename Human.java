public abstract class Human {
    protected String name;
    protected int age;
    protected boolean isFemale;
    public Human(String name, int age, boolean isFemale) {
        this.name = name;
        this.age = age;
        this.isFemale = isFemale;
    }
    public abstract void introduce();

    public void inf() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Is female: " + isFemale );
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public boolean isFemale() {
        return isFemale;
    }

    public void setFemale(boolean female) {
        isFemale = female;
    }


}