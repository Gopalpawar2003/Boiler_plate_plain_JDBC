package com.training.jdbc.student.dao.impl;

import com.training.jdbc.student.dao.*;
import com.training.jdbc.student.model.Student;
import com.training.jdbc.student.util.DBConnectionUtil;

import java.sql.*;
import java.util.*;

public class StudentDAOImpl implements StudentDAO {

    @Override
    public boolean save(Student student) throws DataAccessException {

        String sql = "INSERT INTO student (roll_number, full_name, email, age, active) VALUES (?, ?, ?, ?, ?)";

        try (
                Connection conn = DBConnectionUtil.getConnection();
                PreparedStatement preparedStatement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {

            preparedStatement.setString(1, student.getRollNumber());
            preparedStatement.setString(2, student.getFullName());
            preparedStatement.setString(3, student.getEmail());
            preparedStatement.setInt(4, student.getAge());
            preparedStatement.setBoolean(5, student.isActive());

            int rows = preparedStatement.executeUpdate();

            if (rows > 0) {

                ResultSet rs = preparedStatement.getGeneratedKeys();

                if (rs.next()) {
                    student.setId(rs.getLong(1));
                }

                return true;
            }

            return false;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Error saving student", e);
        }
    }

    @Override
    public Student findById(Long id) throws DataAccessException {

        String sql = "SELECT * FROM student WHERE id = ?";

        try (
                Connection conn = DBConnectionUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setLong(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

            return null;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Error finding student by id", e);
        }
    }

    // ---------------- FIND BY ROLL NUMBER ----------------
    @Override
    public Student findByRollNumber(String rollNumber) throws DataAccessException {

        String sql = "SELECT * FROM student WHERE roll_number = ?";

        try (
                Connection conn = DBConnectionUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, rollNumber);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

            return null;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Error finding student by roll number", e);
        }
    }

    // ---------------- FIND BY EMAIL ----------------
    @Override
    public Student findByEmail(String email) throws DataAccessException {

        String sql = "SELECT * FROM student WHERE email = ?";

        try (
                Connection conn = DBConnectionUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

            return null;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Error finding student by email", e);
        }
    }

    // ---------------- FIND ALL ----------------
    @Override
    public List<Student> findAll() throws DataAccessException {

        String sql = "SELECT * FROM student";

        List<Student> students = new ArrayList<>();

        try (
                Connection conn = DBConnectionUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {
                students.add(mapRow(rs));
            }

            return students;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Error fetching all students", e);
        }
    }

    // ---------------- FIND ALL ACTIVE ----------------
    @Override
    public List<Student> findAllActiveStudents() throws DataAccessException {

        String sql = "SELECT * FROM student WHERE active = true";

        List<Student> students = new ArrayList<>();

        try (
                Connection conn = DBConnectionUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {
                students.add(mapRow(rs));
            }

            return students;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Error fetching active students", e);
        }
    }

    // ---------------- UPDATE ----------------
    @Override
    public boolean update(Student student) throws DataAccessException {

        String sql = "UPDATE student SET roll_number=?, full_name=?, email=?, age=?, active=? WHERE id=?";

        try (
                Connection conn = DBConnectionUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, student.getRollNumber());
            ps.setString(2, student.getFullName());
            ps.setString(3, student.getEmail());
            ps.setInt(4, student.getAge());
            ps.setBoolean(5, student.isActive());
            ps.setLong(6, student.getId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Error updating student", e);
        }
    }

    // ---------------- DELETE ----------------
    @Override
    public boolean deleteById(Long id) throws DataAccessException {

        String sql = "DELETE FROM student WHERE id = ?";

        try (
                Connection conn = DBConnectionUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setLong(1, id);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Error deleting student", e);
        }
    }

    // ---------------- DEACTIVATE ----------------
    @Override
    public boolean deactivateById(Long id) throws DataAccessException {

        String sql = "UPDATE student SET active = false WHERE id = ?";

        try (
                Connection conn = DBConnectionUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setLong(1, id);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Error deactivating student", e);
        }
    }

    // ---------------- RESULTSET → STUDENT ----------------
    private Student mapRow(ResultSet rs) throws SQLException {

        Student s = new Student();

        s.setId(rs.getLong("id"));
        s.setRollNumber(rs.getString("roll_number"));
        s.setFullName(rs.getString("full_name"));
        s.setEmail(rs.getString("email"));
        s.setAge(rs.getInt("age"));
        s.setActive(rs.getBoolean("active"));

        Timestamp ts = rs.getTimestamp("created_at");

        if (ts != null) {
            s.setCreatedAt(ts.toLocalDateTime());
        }

        return s;
    }
}