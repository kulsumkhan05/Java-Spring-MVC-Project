package com.sms.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.sms.model.Coffee;

@Repository
public class CoffeeDAOImpl implements CoffeeDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void saveCoffee(Coffee coffee) {
        String sql = "INSERT INTO coffee(coffee_name, price, type, quantity) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                coffee.getCoffeeName(),
                coffee.getPrice(),
                coffee.getType(),
                coffee.getQuantity());
    }

    @Override
    public List<Coffee> getAllCoffee() {
        String sql = "SELECT * FROM coffee";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Coffee c = new Coffee();
            c.setId(rs.getInt("id"));
            c.setCoffeeName(rs.getString("coffee_name"));
            c.setPrice(rs.getDouble("price"));
            c.setType(rs.getString("type"));
            c.setQuantity(rs.getInt("quantity"));
            return c;
        });
    }

    @Override
    public void deleteCoffee(int id) {
        String sql = "DELETE FROM coffee WHERE id=?";
        jdbcTemplate.update(sql, id);
    }
}