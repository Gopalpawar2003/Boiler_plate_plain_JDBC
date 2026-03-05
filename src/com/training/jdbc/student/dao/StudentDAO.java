package com.training.jdbc.student.dao;

import com.training.jdbc.student.model.Student;

import java.util.List;

public interface StudentDAO {
    // Create
    boolean save(Student student) throws DataAccessException;               // returns true if inserted successfully

    // Read
    Student findById(Long id) throws DataAccessException;
    Student findByRollNumber(String rollNumber) throws DataAccessException;
    Student findByEmail(String email) throws DataAccessException;
    List<Student> findAll() throws DataAccessException;
    List<Student> findAllActiveStudents() throws DataAccessException;

    // Update
    boolean update(Student student) throws DataAccessException;             // update all fields except id & created_at

    // Delete
    boolean deleteById(Long id) throws DataAccessException;
    boolean deactivateById(Long id) throws DataAccessException;
}
