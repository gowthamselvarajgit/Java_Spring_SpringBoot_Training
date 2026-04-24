class Student{
    int rollNumber;
    String name;
    String parentsName;
    String emailId;
    
    Student(int rollNumber, String name, String parentsName, String emailId){
        this.rollNumber = rollNumber;
        this.name = name;
        this.parentsName = parentsName;
        this.emailId = emailId;
    }

    public void display(){
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Parents Name: " + parentsName);
        System.out.println("Email ID: " + emailId);
    }
}
public class ParametrizedConstructor{
    public static void main(String[] args){
        Student gowtham = new Student(1,"Gowtham","Selvaraj","gowtham26.work@gmail.com");
        gowtham.display();
        System.out.println();
        Student mahima = new Student(2, "Mahima Pranavi", "Ramesh Kumar", "mahimapranavi.work@gmail.com");
        mahima.display();
    }
}