package com.gdomcasb.aad.repository;

import com.gdomcasb.aad.model.Enrollment;
import com.gdomcasb.aad.model.Module;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
@Slf4j
public class EnrollmentRepository {

    private final JdbcTemplate jdbcTemplate;
    private SimpleJdbcCall countEnrollmentsFn;

    private static final String SQL_INSERT = """
            INSERT INTO matricula (id_alumno, id_modulo, fecha)
            VALUES (?, ?, CURRENT_DATE)
            """;

    private static final String SQL_FIND_ALL = """
            SELECT id_alumno, id_modulo, fecha
            FROM matricula
            """;

    private static final String SQL_FIND_BY_STUDENT = """
            SELECT id_alumno, id_modulo, fecha
            FROM matricula
            WHERE id_alumno = ?
            """;

    private static final String SQL_DELETE = """
            DELETE FROM matricula
            WHERE id_alumno = ? AND id_modulo = ?
            """;

    private static final String SQL_COUNT = """
            SELECT count_enrollments(?) AS total
            """;

    public EnrollmentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;

        this.countEnrollmentsFn = new SimpleJdbcCall(jdbcTemplate)
                .withFunctionName("count_enrollments");
    }


    @Transactional
    public Enrollment createEnrollment(Enrollment e, List<Module> modules) {
        if (e == null || e.getStudentId() <= 0)
            throw new IllegalArgumentException("Enrollment requires valid studentId");
        if (modules == null || modules.isEmpty())
            throw new IllegalArgumentException("Enrollment requires at least one module");


        jdbcTemplate.batchUpdate(SQL_INSERT, modules, modules.size(), (ps, m) -> {
            ps.setInt(1, e.getStudentId());
            ps.setInt(2, m.getId());
        });


        log.info("Enrollment OK for student {} with {} modules", e.getStudentId(), modules.size());
        return e;
    }


    public List<Enrollment> findAll() {
        return jdbcTemplate.query(SQL_FIND_ALL, (rs, rowNum) -> mapEnrollment(rs));
    }


    public List<Enrollment> findByStudent(int studentId) {
        return jdbcTemplate.query(SQL_FIND_BY_STUDENT, (rs, rowNum) -> mapEnrollment(rs), studentId);
    }


    public boolean delete(int studentId, int moduleId) {
        int deleted = jdbcTemplate.update(SQL_DELETE, studentId, moduleId);
        boolean success = deleted > 0;
        log.info("Delete enrollment for student {} and module {}: {}", studentId, moduleId, success ? "OK" : "NOT FOUND");
        return success;
    }


    public int countEnrollments(int studentId) {
        MapSqlParameterSource in = new MapSqlParameterSource()
                .addValue("student_id", studentId);

        // Ejecuta la función y obtiene el resultado
        return countEnrollmentsFn.executeFunction(Integer.class, in);
    }


    private Enrollment mapEnrollment(ResultSet rs) throws SQLException {
        Enrollment e = new Enrollment();
        e.setStudentId(rs.getInt("id_alumno"));
        e.setModuleId(rs.getInt("id_modulo"));
        if (rs.getDate("fecha") != null) {
            e.setDate(rs.getDate("fecha").toLocalDate());
        }
        return e;
    }
}


