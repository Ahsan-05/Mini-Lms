import java.util.ArrayList;

public class Studentlist  {
    
    ArrayList<Student>student=new ArrayList<Student>();
    
    // CONSTRUCTOR
    public boolean Addstudent(Student other ){
        student.add(other);
        return true;
    }
    public boolean Removestudent(Student other){
      if (student.contains(other)) {
        student.remove(other); 
        return true;
      }
      else{
        return false;
      }
        
    }

    // SORTING BY NAME
    public void sortbyName(){
        for (int i = 0; i < student.size(); i++) {
           for (int j = i+1; j < student.size(); j++) {
            if (student.get(i).compareToName(student.get(j))>0){
                  
                Student temp=student.get(i);
                  student.set(i,student.get(j) );
                  student.set(j, temp);
           }
           }
        }
    }
     
    // SORTING BY SEATNUMBER
    public void sortbySeatnumber(){
        for (int i = 0; i < student.size(); i++) {
           for (int j = i+1; j < student.size(); j++) {
            if (student.get(i).compareToSeatNumber(student.get(j))>0){
                  
                  Student temp=student.get(i);
                  student.set(i,student.get(j) );
                  student.set(j, temp);
           }
           }
            
        }
       
       
    }

    @Override
    public String toString() {
        String output="";
        for (int index = 0; index < student.size(); index++) {
            output += "Student = "+student.get(index).getName()+" , Seat number = "+student.get(index).getSeatnumber()+"\n";
        }
        return output;
    }


    
    
}