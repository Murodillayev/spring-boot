package uz.pdp.warehouse.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uz.pdp.warehouse.model.Warehouse;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class WarehouseRepository {

    private final JdbcTemplate jdbcTemplate;

    public WarehouseRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Warehouse warehouse) {
        String query = "INSERT INTO warehouse(id, name) VALUES (?, ?)";
        jdbcTemplate.update(query, warehouse.getId(), warehouse.getName());
    }

    public List<Warehouse> findAll() {

        String query = "SELECT * FROM warehouse";

        return jdbcTemplate.query(query,
                (rs, rowNum) -> {
                    Warehouse warehouse = new Warehouse();
                    warehouse.setName(rs.getString("name"));
                    warehouse.setId(rs.getString("id"));
                    return warehouse;
                });

    }
}
