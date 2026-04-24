import java.util.Scanner;

class Person{
    String name;
    int age;
    String gender;
    
    public Person(String name, int age, String gender){
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public void displayDetails(){
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
        System.out.println("Gender: " + this.gender);
    }
}

class Doctor extends Person{
    String specialization;

    public Doctor(String name, int age, String gender, String specialization){
        super(name, age, gender);
        this.specialization = specialization;
    }

    public void displaySpecialization(){
        System.out.println("Specialization: " + specialization);
    }
}

class Patient extends Person{
    String disease;

    public Patient(String name, int age, String gender, String disease){
        super(name, age, gender);
        this.disease = disease;
    }

    public void displayDisease(){
        System.out.println("Disease: " + this.disease);
    }
}

class Staff extends Person{
    String role;

    public Staff(String name, int age, String gender, String role){
        super(name, age, gender);
        this.role = role;
    }

    public void displayRole(){
        System.out.println("Role: " + this.role);
    }
}

public class HospitalManagementSystem{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Doctor gowtham = new Doctor("Gowtham", 22, "Male" , "Cardiology");
        Patient ram = new Patient("Ram", 19, "Male", "Vizing");
        Staff mariya = new Staff("Mariya", 21, "Female", "PA");

        gowtham.displayDetails();
        gowtham.displaySpecialization();

        ram.displayDetails();
        ram.displayDisease();

        mariya.displayDetails();
        mariya.displayRole();

    }
}