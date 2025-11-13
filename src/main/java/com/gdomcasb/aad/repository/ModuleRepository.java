package com.gdomcasb.aad.repository;


import com.gdomcasb.aad.model.Module;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
@Slf4j
public class ModuleRepository implements CrudRepository<Module> {

    private static final String SQL_INSERT = """
            INSERT INTO modulo (codigo, nombre, horas)
            VALUES (?, ?, ?)
            """;

    private static final String SQL_SELECT_BY_ID = """
            SELECT id_modulo, codigo, nombre, horas
            FROM modulo
            WHERE id_modulo = ?
            """;

    private static final String SQL_FIND_ALL = """
            SELECT id_modulo, codigo, nombre, horas
            FROM modulo
            """;

    private static final String SQL_UPDATE = """
            UPDATE modulo
            SET codigo = ?, nombre = ?, horas = ?
            WHERE id_modulo = ?
            """;

    private static final String SQL_DELETE = """
            DELETE FROM modulo
            WHERE id_modulo = ?
            """;

    private final DataSource dataSource;

    public ModuleRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /**
     * @param m
     * @return
     */
    @Override
    public Module insert(Module m) {
        if (m == null) throw new IllegalArgumentException("Module cannot be null");

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, m.getCode());
            ps.setString(2, m.getName());
            ps.setInt(3, m.getHours());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    m.setId(keys.getInt(1));
                }
            }

            log.info("create OK: {}", m);
            return m;

        } catch (SQLException e) {
            throw new RuntimeException("Error creating Module", e);
        }
    }

    @Override
    public List<Module> findAll() {
        List<Module> modules = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Module m = new Module();
                m.setId(rs.getInt("id_modulo"));
                m.setCode(rs.getString("codigo"));
                m.setName(rs.getString("nombre"));
                m.setHours(rs.getInt("horas"));
                modules.add(m);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error reading all Modules", e);
        }

        return modules;
    }

    @Override
    public Module findById(int id) {
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_BY_ID)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Module m = new Module();
                    m.setId(rs.getInt("id_modulo"));
                    m.setCode(rs.getString("codigo"));
                    m.setName(rs.getString("nombre"));
                    m.setHours(rs.getInt("horas"));
                    return m;
                } else {
                    log.info("Module not found with id={}", id);
                    return null;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error reading Module id=" + id, e);
        }
    }

    @Override
    public Module update(Module m) {
        if (m == null || m.getId() <= 0) {
            throw new IllegalArgumentException("update requires a Module with valid id");
        }

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

            ps.setString(1, m.getCode());
            ps.setString(2, m.getName());
            ps.setInt(3, m.getHours());
            ps.setInt(4, m.getId());

            int updated = ps.executeUpdate();
            if (updated == 0) {
                throw new RuntimeException("Module not found for update: id=" + m.getId());
            }

            log.info("update OK: {}", m);
            return m;

        } catch (SQLException e) {
            throw new RuntimeException("Error updating Module id=" + m.getId(), e);
        }
    }

    @Override
    public boolean delete(Module m) {
        if (m == null || m.getId() <= 0) {
            throw new IllegalArgumentException("delete requires a Module with valid id");
        }

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {

            ps.setInt(1, m.getId());
            int deleted = ps.executeUpdate();

            boolean ok = deleted > 0;
            log.info("delete {} for id={}", ok ? "OK" : "NOOP", m.getId());
            return ok;

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting Module id=" + m.getId(), e);
        }
    }
}
