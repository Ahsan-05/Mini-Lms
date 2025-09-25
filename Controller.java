
public class Controller{
    public Controller(){
        run();
    }
    public void run(){
        Student s1=new Student("Mohib","B24110006146");
        Student s2=new Student("Sheikh wajihuddin","B24110006130");
        Student s3=new Student("hasnain","B24110006051");
        Student s4=new Student();

        Course c1=new Course("BSCS-411","Discrete Mathematics","3+0");
        Course c2=new Course("BSCS-413","Object Oriented Programming","2+1");
        Course c3=new Course();
        Course c4=new Course("BSCS-401","Digital Computer Design Fundamentals","2+1");


        System.out.println();
        Studentlist dcs =new Studentlist();
        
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

        // PRINTING STUDENTS
        System.out.println(dcs);

        System.out.println("after");
        dcs.sortbySeatnumber();
        System.out.println(dcs);

        System.out.println();
        Courselist semester2=new Courselist();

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

        //  TO PRINT
        System.out.println(semester2);
    
        }
}