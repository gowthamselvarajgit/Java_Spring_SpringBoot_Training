package org.gowtham.SpringBootRest.repository;

import org.gowtham.SpringBootRest.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

//    List<Student> students = new ArrayList<>(Arrays.asList(
//            new Student(101, "Gowtham", "9345441411"),
//            new Student(102, "Mahima", "9344677805"),
//            new Student(103, "Shreya", "9488954026")
//    ));
//
//    public void save(Student student){
//        students.add(student);
//    }
//
//    public List<Student> findAll(){
//        return students;
//    }
//
//    public Student getStudentById(int rollNumber){
//        for (Student student : students){
//            if (student.getRollNumber() == rollNumber){
//                return student;
//            }
//        }
//        return null;
//    }
//
//    public void update(Student student){
//        for (Student student1 : students){
//            if (student1.getRollNumber() == student.getRollNumber()){
//                student1.setName(student.getName());
//                student1.setMobileNumber(student.getMobileNumber());
//            }
//        }
//    }
//
//    public void delete(int rollNumber){
//        for(Student student : students){
//            if(student.getRollNumber() == rollNumber){
//                students.remove(student);
//            }
//        }
//    }

}
