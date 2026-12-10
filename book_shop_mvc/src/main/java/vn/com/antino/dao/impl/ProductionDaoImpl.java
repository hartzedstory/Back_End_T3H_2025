package vn.com.antino.dao.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Repository;
import vn.com.antino.dao.ProductionDao;
import vn.com.antino.model.ProductionModel;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

@Repository
public class ProductionDaoImpl implements ProductionDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<ProductionModel> getProduction() {
        String sql = "select * from production";
        List<ProductionModel> productionModels = jdbcTemplate.query(sql, new RowMapper<ProductionModel>() {
            @Nullable
            @Override
            public ProductionModel mapRow(ResultSet rs, int rowNum) throws SQLException {
                ProductionModel model = new ProductionModel();
                model.setId(rs.getInt("id"));
                model.setTitle(rs.getString("title"));
                model.setAuthor(rs.getString("author"));
                model.setDescription(rs.getString("description"));
                model.setGenre(rs.getString("genre"));
                model.setPublisher(rs.getString("publisher"));
                model.setPrice(rs.getDouble("price"));
                model.setDiscountPercent(rs.getDouble("discount_percent"));
                model.setStockQuantity(rs.getInt("stock_quantity"));
                model.setCategory(rs.getString("category"));
                return model;
            }
        });
        return  productionModels;
    }
}
