package com.training.jdbc.student;

import com.training.jdbc.student.dao.*;
import com.training.jdbc.student.dao.impl.StudentDAOImpl;
import com.training.jdbc.student.model.Student;

import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

        StudentDAO dao = new StudentDAOImpl();

        Student student1 = new Student("0121R101", "Rahul ", "rahul@mail.com", 20);
        Student student2 = new Student("0121R102", "Ankit ", "ankit@mail.com", 21);
        Student student3 = new Student("0121R103", "Priya ", "priya@mail.com", 22);

        dao.save(student1);
        dao.save(student2);
        dao.save(student3);

        Student found = dao.findByRollNumber("0121R101");
        System.out.println(found.getFullName());

        student1.setEmail("rahul_new@mail.com");
        student1.setAge(23);
        dao.update(student1);

        dao.deactivateById(student2.getId());

        dao.deleteById(student3.getId());

        List<Student> active = dao.findAllActiveStudents();

        for (Student s : active) {
            System.out.println(s.getFullName());
        }
    }
}