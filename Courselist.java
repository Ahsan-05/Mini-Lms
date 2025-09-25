import java.util.ArrayList;
public class Courselist {
    
    ArrayList<Course> course=new ArrayList<Course>();
   
    public boolean Addcourse(Course other ){
        course.add(other);
        return true;
    }
    public boolean Removecourse(Course other){
      if (course.contains(other)) {
        course.remove(other); 
        return true;
      }
      else{
        return false;
      }
        
      
        
    }
    

    @Override
public String toString() {
    String output="";
    for (int index = 0; index < course.size(); index++) {
        output+="Course Name = "+course.get(index).getcoursename()+" , Cousre Code = "+course.get(index).getcoursecode()+" , Credit hour = "+course.get(index).getCredithour()+"\n";
    }
    return output;
}

}
