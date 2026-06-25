public class Student {

    // Instance Variables
    private int id;
    private String name;
    private double marks;

    // Constructor
    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // Getter for ID
    public int getId() {
        return id;
    }

    // Setter for ID
    public void setId(int id) {
        this.id = id;
    }

    // Getter for Name
    public String getName() {
        return name;
    }

    // Setter for Name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for Marks
    public double getMarks() {
        return marks;
    }

    // Setter for Marks
    public void setMarks(double marks) {
        this.marks = marks;
    }

    // Display Student Details
    @Override
    public String toString() {
        return "ID: " + id +
               ", Name: " + name +
               ", Marks: " + marks;
    }
}