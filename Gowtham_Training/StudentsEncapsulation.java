import java.util.Scanner;

class Students{
    private String studentName;
    private String rollNumber;
    private String mobileNumber;
    private String emailId;
    private String parentsName;

    public Students(String studentName, String rollNumber, String mobileNumber, String emailId, String parentsName){
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.mobileNumber = mobileNumber;
        this.emailId = emailId;
        this.parentsName = parentsName;
    }

    public void setStudentName(String studentName){
        this.studentName = studentName;
    }
    public String getStudentName(){
        return studentName;
    }

    public void setRollNumber(String rollNumber){
        this.rollNumber = rollNumber;
    }
    public String getRollNumber(){
        return rollNumber;
    }

    public void setMobileNumber(String mobileNumber){
        this.mobileNumber = mobileNumber;
    }
    public String getMobileNumber(){
        return mobileNumber;
    }

    public void setEmailId(String emailId){
        this.emailId = emailId;
    }
    public String getEmailId(){
        return emailId;
    }

    public void setParentsName(String parentsName){
        this.parentsName = parentsName;
    }
    public String getParentsName(){
        return parentsName;
    }
    
}

public class StudentsEncapsulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student Name: ");
        String studentName = sc.nextLine();

        System.out.println("Enter the Roll Number: ");
        String rollNumber = sc.nextLine();

        System.out.println("Enter Student Mobile Number: ");
        String mobileNumber = sc.nextLine();

        System.out.println("Enter the Email Id: ");
        String emailId = sc.nextLine();

        System.out.println("Enter Parents Name: ");
        String parentsName = sc.nextLine();

        Students student1 = new Students("XXXX", "XXXX", "XXXX", "XXXX", "XXXX");

        student1.setStudentName(studentName);
        student1.setRollNumber(rollNumber);
        student1.setMobileNumber(mobileNumber);
        student1.setEmailId(emailId);
        student1.setParentsName(parentsName);

        System.out.println("Student 1 Details: ");
        System.out.println("Name: " + student1.getStudentName());
        System.out.println("Roll Number: " + student1.getRollNumber());
        System.out.println("Mobile Number: " + student1.getMobileNumber());
        System.out.println("Email Id: " + student1.getEmailId());
        System.out.println("Parents Name: " + student1.getParentsName());
    }
}