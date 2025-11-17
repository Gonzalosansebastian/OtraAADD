package com.gdomcasb.aad.repository;

import com.gdomcasb.aad.model.Enrollment;
import com.gdomcasb.aad.model.Module;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
@Slf4j
public class EnrollmentRepository {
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

    private final DataSource dataSource;

    public EnrollmentRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Enrollment createEnrollment(Enrollment e, List<Module> modules) {
        if (e == null || e.getStudentId() <= 0)
            throw new IllegalArgumentException("Enrollment requires valid studentId");

        if (modules == null || modules.isEmpty())
            throw new IllegalArgumentException("Enrollment requires at least one module");

        try (Connection conn = dataSource.getConnection()) {

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(SQL_INSERT)) {
                for (Module m : modules) {
                    if (m.getId() <= 0)
                        throw new IllegalArgumentException("Module must have a valid id");

                    ps.setInt(1, e.getStudentId());
                    ps.setInt(2, m.getId());
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            conn.commit();
            log.info("Enrollment OK for student {} with {} modules", e.getStudentId(), modules.size());
            return e;

        } catch (SQLException ex) {
            log.error("Error creating enrollment for student {}: {}", e.getStudentId(), ex.getMessage());
            // rollback seguro si hubo error
            try {
                dataSource.getConnection().rollback();
            } catch (SQLException rollbackEx) {
                log.error("Rollback failed: {}", rollbackEx.getMessage());
            }
            throw new RuntimeException("Error creating enrollment", ex);
        }
    }

    public List<Enrollment> findAll() {
        List<Enrollment> list = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error reading all enrollments", e);
        }
        return list;
    }

    public List<Enrollment> findByStudent(int studentId) {
        List<Enrollment> list = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_STUDENT)) {

            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error reading enrollments for student " + studentId, e);
        }
        return list;
    }

    public boolean delete(int studentId, int moduleId) {
        if (studentId <= 0 || moduleId <= 0) {
            throw new IllegalArgumentException("Both studentId and moduleId must be valid");
        }

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {

            ps.setInt(1, studentId);
            ps.setInt(2, moduleId);

            int deleted = ps.executeUpdate();
            boolean success = deleted > 0;

            log.info("Delete enrollment for student {} and module {}: {}", studentId, moduleId, success ? "OK" : "NOT FOUND");

            return success;

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting enrollment for student " + studentId + " and module " + moduleId, e);
        }
    }

    public int countEnrollments(int studentId) {
        try (Connection con = dataSource.getConnection();
             CallableStatement cs = con.prepareCall("{ ? = call count_enrollments(?) }")) {
            cs.registerOutParameter(1, Types.INTEGER);
            cs.setInt(2, studentId);
            cs.execute();
            int total = cs.getInt(1);
            System.out.println("Total enrollments: " + total);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return studentId;
    }

    private Enrollment mapRow(ResultSet rs) throws SQLException {
        Enrollment e = new Enrollment();
        e.setStudentId(rs.getInt("id_alumno"));
        e.setModuleId(rs.getInt("id_modulo"));
        Date fecha = rs.getDate("fecha");
        if (fecha != null) {
            e.setDate(fecha.toLocalDate());
        }
        return e;
    }
}


