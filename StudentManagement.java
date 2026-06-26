import java.util.*;

public class StudentManagement {
    static ArrayList<Student> students= new ArrayList<>();
    public static void main (String[] args ){
        Scanner sc= new Scanner(System.in);
        while(true){
            System.out.println("\n===== Student Management System ======");
            System.out.println("1. Add Student ");
            System.out.println("2.View Students");
            System.out.println("3.Search Student");
            System.out.println("4.Delete Student");
            System.out.println("5.Exit");
            System.out.print("Enter Your Choice ");
            int choice = sc.nextInt();

            switch(choice){
                case 1:
                    addStudent(sc);
                    break;
                case 2:
                    viewStudent(sc);
                    break;
                case 3:
                    searchStudent(sc);
                    break;
                case 4:
                    deleteStudent(sc);
                    break;
                case 5:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.print("Invalid Choice");

            }
        }
    }
 public static void addStudent(Scanner sc){
        System.out.print("Enter ID:");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name:");
        String name = sc.nextLine();
        System.out.print("Enter Marks:");
        double marks = sc.nextDouble();
        Student s= new Student(id,name,marks);
        students.add(s);
        System.out.println("Student Added Successfully");

    }
public static void deleteStudent(Scanner sc){
    System.out.print("Enter Student ID to Delete: ");
    int id =  sc.nextInt();
    Iterator<Student> iterator = students.iterator();
    while(iterator.hasNext()){
        Student s= iterator.next();
        if(s.getId()==id){
            iterator.remove();
            System.out.println("Student Deleted Successfully");
            return;

        }
    }
System.out.println("Student Not Found");
}
public static void viewStudent(Scanner sc){
    if(students.isEmpty()){
        System.out.println("No Students Found");
        return;

    }
    for (Student s:students){
        System.out.println(s);
    }
}
public static void searchStudent(Scanner sc){
    System.out.print("Enter Student Id to search: ");
    int id = sc.nextInt();
    for (Student s: students){
        if (s.getId() == id) {
            System.out.println("Student Found");
            System.out.println(s);
            return;
        }
    }
    System.out.println("Student not found");
}
}
