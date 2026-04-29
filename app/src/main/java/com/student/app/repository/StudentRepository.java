package com.student.app.repository;

import com.student.app.model.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class StudentRepository {

    private final JdbcTemplate jdbcTemplate;

    // 🔹 Central RowMapper (clean + reusable)
    private final RowMapper<Student> rowMapper = (rs, rowNum) ->
            new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("course")
            );

    // ✅ CREATE
    public void save(Student student) {
        String sql = "INSERT INTO students (name, email, course) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql,
                student.getName(),
                student.getEmail(),
                student.getCourse());
    }

    // ✅ READ ALL
    public List<Student> findAll() {
        return jdbcTemplate.query("SELECT * FROM students", rowMapper);
    }

    // ✅ READ BY ID (safe version using Optional)
    public Optional<Student> findById(Integer id) {
        String sql = "SELECT * FROM students WHERE id=?";

        List<Student> list = jdbcTemplate.query(sql, rowMapper, id);

        if (list.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(list.get(0));
    }

    // ✅ UPDATE
    public int update(Integer id, Student student) {
        String sql = "UPDATE students SET name=?, email=?, course=? WHERE id=?";
        return jdbcTemplate.update(sql,
                student.getName(),
                student.getEmail(),
                student.getCourse(),
                id);
    }

    // ✅ DELETE
    public int delete(Integer id) {
        String sql = "DELETE FROM students WHERE id=?";
        return jdbcTemplate.update(sql, id);
    }
}