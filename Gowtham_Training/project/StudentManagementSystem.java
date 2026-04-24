import java.util.ArrayList;

abstract class Person{
    abstract void displayInfo();
}
class Student extends Person{
    private String rollNumber;
    private String name;
    private String department;
    private String mobileNumber;

    public Student(String rollNumber, String name, String department, String mobileNumber){
        this.rollNumber = rollNumber;
        this.name = name;
        this.department = department;
        this.mobileNumber = mobileNumber;
    }

    public void setrollNumber(String rollNumber){
        this.rollNumber = rollNumber;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setDepartment(String department){
        this.department = department;
    }
    public void setMobileNumber(String mobileNumber){
        this.mobileNumber = mobileNumber;
    }

    public String getrollNumber(){
        return this.rollNumber;
    }
    public String getName(){
        return this.name;
    }
    public String getDepartment(){
        return this.department;
    }
    public String getMobileNumber(){
        return this.mobileNumber;
    }

    @Override
    void displayInfo(){
        System.out.println("Student: " + this.rollNumber + " - " + this.name + " - " +  this.department + " - " + this.mobileNumber);
    }
}

class GraduateStudent extends Student{
   private String specialization;

   public GraduateStudent(String rollNumber, String name, String department, String mobileNumber, String specialization ){
        super(rollNumber, name, department, mobileNumber);
        this.specialization = specialization;
   }
   
   public void setSpecialization(String specialization){
        this.specialization = specialization;
   }
   
   public String getSpecialization(){
        return specialization;
   }

   @Override
   void displayInfo(){
    super.displayInfo();
    System.out.println("Specialization: " + this.specialization);
   }

}

public class StudentManagementSystem{
    public static void main(String[] args){
        ArrayList<Person> students = new ArrayList<>();

        students.add(new Student("7376211EI109","Gowtham Selvaraj", "Electronics and Instrumentation", "9345441411"));
        students.add(new Student("7376211EI124", "Mahima Pranvi", "Electronics and Instrumentation", "9344677805"));

        students.add(new GraduateStudent("7376211EI100", "Kanchana", "Electronics and Instrumentation Engineering", "9976510228", "Mother"));

        for(Person s : students) { 
            s.displayInfo();
            System.out.println("______________________");
        }
    }
}
