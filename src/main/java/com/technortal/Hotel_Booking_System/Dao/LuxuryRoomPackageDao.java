package com.technortal.Hotel_Booking_System.Dao;

import com.technortal.Hotel_Booking_System.DB.DbConfig;
import com.technortal.Hotel_Booking_System.entity.Luxury_room_Package;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class LuxuryRoomPackageDao {
    private JdbcTemplate jdbcTemplate= DbConfig.getJdbcTemplate();

    public List<Luxury_room_Package> getAllPackage() {
        return jdbcTemplate.query(
                "SELECT * FROM luxury_room_package",
                new BeanPropertyRowMapper<>(Luxury_room_Package.class)
        );
    }
}
