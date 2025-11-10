package com.gdomcasb.aad.repository;

import com.gdomcasb.aad.model.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
@Slf4j
public class StudentJdbcRepository implements CrudRepository<Student> {

    private static final String SQL_INSERT = """
            INSERT INTO  (id_alumno, nif, nombre, email)
            VALUES (?, ?, ?, ?)
            """;
    private static final String SQL_SELECT_BY_ID = """
            SELECT id_alumno, nif,  nombre, email
            FROM alumno
            WHERE id_alumno = ?
            """;
    private static final String SQL_FIND_ALL = """
            SELECT * FROM ALUMNO
            """;
    private static final String SQL_UPDATE = """
            UPDATE alumno
            SET id_alumno = ?, nif = ?, nombre = ?, email = ?
            WHERE id_alumno = ?
            """;
    private static final String SQL_DELETE = """
            DELETE FROM alumno
            WHERE id_alumno = ?
            """;
    private final DataSource dataSource;

    public StudentJdbcRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Student insert(Student entity) {
        if (entity == null) throw new IllegalArgumentException("Student cannot be null");
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, entity.getId());
            ps.setString(2, entity.getNif());
            ps.setString(3, entity.getName());
            ps.setString(4, entity.getEmail());
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                entity.setId((keys.getInt(1)));
            }

            log.info("create OK: {} ", entity.getId() + ", " + entity.getName() + ", " + entity.getEmail());
            return entity;
        } catch (SQLException e) {
            log.error("Error creating stundent {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_ALL)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Student student = new Student(rs.getInt(1), rs.getString(2), rs);


            }

            return null;
        } catch (SQLException e) {
            return null;
        }
    }


    @Override
    public Student read(Student entity) {
        if (entity == null || entity.getDni() > 0) {
            throw new IllegalArgumentException("read requires a Student with non-null id");
        }
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_BY_ID)) {
            ps.setInt(1, (entity.getDni()));
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Student found = mapRow(rs);
                    log.info("read OK: {}", found);
                    return found;
                } else {
                    log.info("read: no student found with id={}", entity.getDni());
                    return null;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error reading Student id=" + entity.getDni(), e);
        }
    }

    @Override
    public Student update(Student entity) {
        if (entity == null || entity.getDni() > 0) {
            throw new IllegalArgumentException("update requires a Student with non-null id");
        }
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

            ps.setInt(1, entity.getDni());
            ps.setString(2, entity.getName());
            ps.setString(3, entity.getEmail());
            int updated = ps.executeUpdate();
            if (updated == 0) {
                throw new RuntimeException("Student not found for update: id=" + entity.getDni());
            }
            log.info("update OK: {}", entity);
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Error updating Student id=" + entity.getDni(), e);
        }
    }

    @Override
    public boolean delete(Student entity) {
        if (entity == null || entity.getDni() > 0) {
            throw new IllegalArgumentException("delete requires a Student with non-null id");
        }
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {
            ps.setInt(1, (entity.getDni()));
            int deleted = ps.executeUpdate();
            boolean ok = deleted > 0;
            log.info("delete {} for id={}", ok ? "OK" : "NOOP", entity.getDni());
            return ok;
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting Student id=" + entity.getDni(), e);
        }
    }

    private Student mapRow(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.setDni(rs.getInt("id"));
        s.setName(rs.getString("name"));
        s.setEmail(rs.getString("email"));
// NUMERIC maps fine to BigDecimal; if you use Double in the model, adjust accordingly:
// For example, rs.getBigDecimal("average_grade") != null ?
        return s;
    }
}

