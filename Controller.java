
public class Controller {
    public Controller() throws CloneNotSupportedException {
        run();
    }

    public void run() throws CloneNotSupportedException {
        Student s1 = new Student("Mohib", "B24110006146");
        Student s2 = new Student("Sheikh wajihuddin", "B24110006130");
        Student s3 = new Student("hasnain", "B24110006051");
        Student s4 = new Student();

        Course c1 = new Course("Discrete Mathematics", "BSCS-411", "3+0");
        Course c2 = new Course("Object Oriented Programming", "BSCS-413", "2+1");
        Course c3 = new Course();
        Course c4 = new Course("Digital Computer Design Fundamentals", "BSCS-401", "2+1");

        System.out.println();

        // CREATING OBJECT OF DATATYPE STUDENTLIST

        Studentlist dcs = new Studentlist();

        // CLONE LIST

        Studentlist clonelist = (Studentlist) dcs.clone();

        // USING ADD METHOD OF STUDENTLIST CLASS ADDING STUDENT
        if (dcs.Addstudent(s1)) {
            System.out.println("student enrolled");
        }

        if (dcs.Addstudent(s2)) {
            System.out.println("student enrolled");
        }
        if (dcs.Addstudent(s3)) {
            System.out.println("student enrolled");
        }
        if (dcs.Addstudent(s4)) {
            System.out.println("student enrolled");
        }

        // REMOVING METHOD
        if (dcs.Removestudent(s3)) {
            System.out.println("Student removed ");
        }

       
       // SEARCH BY NAME METHOD
        if (dcs.SearchbyName("Ahsan")) {
            System.out.println("Student Found");
        } else {
            System.out.println("Not Found");
        }
       
        // PRINTING STUDENTS
        System.out.println(dcs);

        System.out.println(".............................AFTER..........................");
        dcs.sortbySeatnumber();
        System.out.println(dcs);

        System.out.println();

        // CREATING OBJECT OF DATATYPE COURSELIST

        Courselist semester2 = new Courselist();

        // CLONED ARRAYLIST
        Courselist clonecourselist = (Courselist) semester2.clone();

        // ADDING COURSES
        if (semester2.Addcourse(c1)) {
            System.out.println("Course added");
        }
        if (semester2.Addcourse(c2)) {
            System.out.println("Course added");
        }
        if (semester2.Addcourse(c3)) {
            System.out.println("Course added");
        }
        if (semester2.Addcourse(c4)) {
            System.out.println("Course added");
        }

        // REMOVE METHOD
        if (semester2.Removecourse(c4)) {
            System.out.println("Course removed");
        }

        // PRINTING COURSES
        System.out.println(semester2);
        System.out.println();

        System.out.println(".............................AFTER..........................");
        semester2.sortbyCourse();
        System.out.println(semester2);

        

    }
}