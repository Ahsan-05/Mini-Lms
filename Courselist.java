import java.util.ArrayList;

public class Courselist implements Cloneable {

  ArrayList<Course> course = new ArrayList<Course>();

  // Method
  public boolean Addcourse(Course other) {
   if (!(course.contains(other))) {
    course.add(other);
    return true;
   }
   else{
    return false;
   }
    
  }

  public boolean Removecourse(Course other) {
    if (course.contains(other)) {
      course.remove(other);
      return true;
    } else {
      return false;
    }

  }

  public void sortbyCourse(){
    for (int i = 0; i < course.size(); i++) {
           for (int j = i+1; j < course.size(); j++) {
            if (course.get(i).compareToCourse(course.get(j))>0){
                  
                  Course temp=course.get(i);
                  course.set(i,course.get(j) );
                  course.set(j, temp);
           }
           }
            
        } 
  }

  // Cloned Method

  @Override
  protected Object clone() throws CloneNotSupportedException {
    Courselist cloned = (Courselist) super.clone();
    cloned.course = new ArrayList<>();
    for (int index = 0; index < course.size(); index++) {
      Course info = course.get(index);
      cloned.course.add(new Course(info));
    }
    return cloned;
  }

  // TOSTRING METHOD
  @Override
  public String toString() {
    String output = "";
    for (int index = 0; index < course.size(); index++) {
      output += "Course Name = " + course.get(index).getcoursename() + " , Cousre Code = "
          + course.get(index).getcoursecode() + " , Credit hour = " + course.get(index).getCredithour() + "\n";
    }
    return output;
  }

}
