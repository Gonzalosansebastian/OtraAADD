package com.gdomcasb.aad.repository;


import com.gdomcasb.aad.model.Module;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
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

    private final JdbcTemplate jdbcTemplate;

    public ModuleRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Module insert(Module m) {
        if (m == null) throw new IllegalArgumentException("Module cannot be null");

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(SQL_INSERT, new String[]{"id_modulo"});
            ps.setString(1, m.getCode());
            ps.setString(2, m.getName());
            ps.setInt(3, m.getHours());
            return ps;
        }, keyHolder);

        if (keyHolder.getKey() != null) {
            m.setId(keyHolder.getKey().intValue());
        }

        log.info("Module created: ID {}", m.getId());
        return m;
    }


    @Override
    public List<Module> findAll() {
        return jdbcTemplate.query(SQL_FIND_ALL, (rs, rowNum) -> mapModule(rs));
    }


    @Override
    public Module findById(int id) {
        List<Module> result = jdbcTemplate.query(SQL_SELECT_BY_ID, (rs, rowNum) -> mapModule(rs), id);
        if (result.isEmpty()) {
            log.info("Module not found with id={}", id);
            return null;
        }
        return result.get(0);
    }


    @Override
    public Module update(Module m) {
        jdbcTemplate.update(SQL_UPDATE, ps -> {
            ps.setString(1, m.getCode());
            ps.setString(2, m.getName());
            ps.setInt(3, m.getHours());
            ps.setInt(4, m.getId());
        });
        log.info("update OK: {}", m);
        return m;
    }


    @Override
    public boolean delete(int id) {
        int deleted = jdbcTemplate.update(SQL_DELETE, id);
        boolean ok = deleted > 0;
        log.info("delete {} for id={}", ok ? "OK" : "NOOP", id);
        return ok;
    }


    private Module mapModule(ResultSet rs) throws SQLException {
        Module m = new Module();
        m.setId(rs.getInt("id_modulo"));
        m.setCode(rs.getString("codigo"));
        m.setName(rs.getString("nombre"));
        m.setHours(rs.getInt("horas"));
        return m;
    }
}
