package com.technortal.Hotel_Booking_System.Dao;

import com.technortal.Hotel_Booking_System.DB.DbConfig;
import com.technortal.Hotel_Booking_System.entity.Package;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class Room_Package_Dao {
    private JdbcTemplate jdbcTemplate= DbConfig.getJdbcTemplate();

    public List<Package> findAllPackages(){
        return jdbcTemplate.query(
                "select * from package",new BeanPropertyRowMapper<>(Package.class));
    }
    public List<Package> insertNewPackages() {
        return jdbcTemplate.query(
                "insert new package", new BeanPropertyRowMapper<>(Package.class));
    }
    public List<Package> updatePackages() {
        return jdbcTemplate.query(
                "update package", new BeanPropertyRowMapper<>(Package.class));
    }
    public List<Package> deletePackages() {
        return jdbcTemplate.query(
                "delete package", new BeanPropertyRowMapper<>(Package.class));
    }

    public List<Package> getAllPackage() {
        return jdbcTemplate.query("select * from package", new BeanPropertyRowMapper<>(Package.class));
    }
}

