package com.technortal.Hotel_Booking_System.Dao;

import com.technortal.Hotel_Booking_System.DB.DbConfig;
import com.technortal.Hotel_Booking_System.entity.Normal_room_Package;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class NormalRoomPackageDao {
    private JdbcTemplate jdbcTemplate= DbConfig.getJdbcTemplate();

    public List<Normal_room_Package> getAllPackage() {
        return jdbcTemplate.query(
                "SELECT * FROM normal_room_package",
                new BeanPropertyRowMapper<>(Normal_room_Package.class)
        );
    }
}


