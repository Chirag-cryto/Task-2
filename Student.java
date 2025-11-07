package scorelogger;

public class Student {
    private final String name;
    private final String rollNumber;
    private final int marks;

    public Student(String name, String rollNumber, int marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public int getMarks() {
        return marks;
    }

    public String toCsvLine() {
        return String.format("%s,%s,%d", name, rollNumber, marks);
    }
}
