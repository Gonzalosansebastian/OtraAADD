package com.gdomcasb.aad.repository;

import com.gdomcasb.aad.model.Module;
import com.gdomcasb.aad.model.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

@Repository
@Slf4j
public class StudentJdbcRepository implements CrudRepository<Student> {

    private final JdbcTemplate jdbcTemplate;

    private static final String SQL_INSERT = """
            INSERT INTO alumno (nif, nombre, email)
            VALUES (?, ?, ?)
            """;

    private static final String SQL_SELECT_BY_ID = """
            SELECT id_alumno, nif, nombre, email
            FROM alumno
            WHERE id_alumno = ?
            """;

    private static final String SQL_FIND_ALL =
            "SELECT id_alumno, nif, nombre, email FROM alumno";

    private static final String SQL_UPDATE = """
            UPDATE alumno
            SET nif = ?, nombre = ?, email = ?
            WHERE id_alumno = ?
            """;

    private static final String SQL_DELETE = """
            DELETE FROM alumno WHERE id_alumno = ?
            """;

    public StudentJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Student insert(Student s) {
        if (s == null) throw new IllegalArgumentException("Student cannot be null");

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(SQL_INSERT, new String[]{"id_alumno"});
            ps.setString(1, s.getNif());
            ps.setString(2, s.getName());
            ps.setString(3, s.getEmail());
            return ps;
        }, keyHolder);

        if (keyHolder.getKey() != null) {
            s.setId(keyHolder.getKey().intValue());
        }

        log.info("create OK: {} ", s.getId() + ", " + s.getName() + ", " + s.getEmail());
        return s;
    }

    @Override
    public List<Student> findAll() {
        return jdbcTemplate.query(SQL_FIND_ALL, (rs, rowNum) -> mapStudent(rs));
    }

    @Override
    public Student findById(int id) {
        List<Student> result = jdbcTemplate.query(SQL_SELECT_BY_ID,
                (rs, rowNum) -> mapStudent(rs), id);

        return result.isEmpty() ? null : result.get(0);
    }

    @Override
    public Student update(Student s) {
        jdbcTemplate.update(SQL_UPDATE, ps -> {
            ps.setString(1, s.getNif());
            ps.setString(2, s.getName());
            ps.setString(3, s.getEmail());
            ps.setInt(4, s.getId());
        });

        log.info("update OK: {}", s);
        return s;
    }

    @Override
    public boolean delete(int id) {
        int deleted = jdbcTemplate.update(SQL_DELETE, id);
        boolean ok = deleted > 0;
        log.info("delete {} for id={}", ok ? "OK" : "NOOP", id);
        return ok;
    }

    private Student mapStudent(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.setId(rs.getInt("id_alumno"));
        s.setNif(rs.getString("nif"));
        s.setName(rs.getString("nombre"));
        s.setEmail(rs.getString("email"));

        List<Module> modules = jdbcTemplate.query(
                "SELECT m.id_modulo, m.nombre FROM matricula mt " +
                        "JOIN modulo m ON mt.id_modulo = m.id_modulo " +
                        "WHERE mt.id_alumno = ?",
                (rs2, rn) -> {
                    Module m = new Module();
                    m.setId(rs2.getInt("id_modulo"));
                    m.setName(rs2.getString("nombre"));
                    return m;
                },
                s.getId()
        );

        s.setModules(modules);
        return s;
    }
}
