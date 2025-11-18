package com.gdomcasb.aad.repository;

import com.gdomcasb.aad.model.Module;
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
            INSERT INTO alumno (nif, nombre, email)
            VALUES (?, ?, ?)
            """;
    private static final String SQL_SELECT_BY_ID = """
            SELECT id_alumno, nif,  nombre, email
            FROM alumno
            WHERE id_alumno = ?
            """;
    private static final String SQL_FIND_ALL =
            "SELECT id_alumno, nif, nombre, email FROM alumno";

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

    /**
     * @param s
     * @return
     */
    @Override
    public Student insert(Student s) {
        if (s == null) throw new IllegalArgumentException("Student cannot be null");
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, s.getNif());
            ps.setString(2, s.getName());
            ps.setString(3, s.getEmail());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    s.setId(keys.getInt(1));
                }
            }

            log.info("create OK: {} ", s.getId() + ", " + s.getName() + ", " + s.getEmail());
            return s;

        } catch (SQLException e) {
            throw new RuntimeException("Error creating student", e);
        }
    }


    @Override
    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_ALL)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("id_alumno"));
                s.setNif(rs.getString("nif"));
                s.setName(rs.getString("nombre"));
                s.setEmail(rs.getString("email"));

                // Obtener lista de módulos usando la tabla matricula
                List<Module> modules = new ArrayList<>();
                try (PreparedStatement ps2 = conn.prepareStatement(
                        "SELECT m.id_modulo, m.nombre " +
                                "FROM matricula mt " +
                                "JOIN modulo m ON mt.id_modulo = m.id_modulo " +
                                "WHERE mt.id_alumno = ?")) {

                    ps2.setInt(1, s.getId());
                    try (ResultSet rs2 = ps2.executeQuery()) {
                        while (rs2.next()) {
                            Module m = new Module();
                            m.setId(rs2.getInt("id_modulo"));
                            m.setName(rs2.getString("nombre"));
                            modules.add(m);
                        }
                    }
                }

                s.setModules(modules);
                students.add(s);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error reading all Students", e);
        }

        return students;
    }


    @Override
    public Student findById(int id) {

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_BY_ID)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs, conn);
                } else {
                    log.info("read: no student found with id={}", id);
                    return null;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error reading Student id=" + id, e);
        }
    }

    /**
     * @param s
     * @return
     */
    @Override
    public Student update(Student s) {
        if (s == null || s.getId() > 0) {
            throw new IllegalArgumentException("update requires a Student with non-null id");
        }
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setString(3, s.getEmail());
            int updated = ps.executeUpdate();
            if (updated == 0) {
                throw new RuntimeException("Student not found for update: id=" + s.getId());
            }
            log.info("update OK: {}", s);
            return s;
        } catch (SQLException e) {
            throw new RuntimeException("Error updating Student id=" + s.getId(), e);
        }
    }


    @Override
    public boolean delete(int id) {
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {
            ps.setInt(1, id);
            int deleted = ps.executeUpdate();
            boolean ok = deleted > 0;
            log.info("delete {} for id={}", ok ? "OK" : "NOOP", id);
            return ok;
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting Student id=" + id, e);
        }
    }

    private Student mapRow(ResultSet rs, Connection conn) throws SQLException {
        Student s = new Student();
        s.setId(rs.getInt("id_alumno"));
        s.setNif(rs.getString("nif"));
        s.setName(rs.getString("nombre"));
        s.setEmail(rs.getString("email"));


        List<Module> modules = new ArrayList<>();
        try (PreparedStatement ps2 = conn.prepareStatement(
                "SELECT m.id_modulo, m.nombre " +
                        "FROM matricula mt JOIN modulo m ON mt.id_modulo = m.id_modulo " +
                        "WHERE mt.id_alumno = ?")) {

            ps2.setInt(1, s.getId());
            try (ResultSet rs2 = ps2.executeQuery()) {
                while (rs2.next()) {
                    Module m = new Module();
                    m.setId(rs2.getInt("id_modulo"));
                    m.setName(rs2.getString("nombre"));
                    modules.add(m);
                }
            }
        }

        s.setModules(modules);
        return s;
    }
}

