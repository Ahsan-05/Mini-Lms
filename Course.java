public class Course {
    private String name;
    private String code;
    private String credithour;

    // CONSTRUCTOR
    public Course(){
        name="Mathematics - I (Calculus)";
        code="BSCS-303";
        credithour="3+0";
        
    }
    public Course(String name,String code,String credithour){
        this.name=name;
        this.code=code;
        this.credithour=credithour;
    }
    
    // SETTER
    public void setCourse(String name,String code,String credithour){
        this.name=name;
        this.code=code;
        this.credithour=credithour;
    }

    // GETTER
    public String getcoursename(){
        return name;
    }

    //  FOR SORTING PURPOSE
    public String getcoursecode(){
        return code;
    }
    public String getCredithour(){
        return credithour;
    }
    
    
    // TO PRINT
    @Override
    public String toString() {
        return "Course Name = "+name+"Cousre Code = "+code+"Credit hour = "+credithour;
    }


}
