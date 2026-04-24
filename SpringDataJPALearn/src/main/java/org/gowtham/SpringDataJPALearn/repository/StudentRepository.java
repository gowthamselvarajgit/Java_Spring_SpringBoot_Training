package org.gowtham.SpringDataJPALearn.repository;

import org.gowtham.SpringDataJPALearn.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

//    @Query("SELECT s FROM Student s WHERE s.name = ?")
    List<Student> findStudentByName(String name);
}
