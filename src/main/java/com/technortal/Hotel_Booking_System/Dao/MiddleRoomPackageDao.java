package com.technortal.Hotel_Booking_System.Dao;

import com.technortal.Hotel_Booking_System.DB.DbConfig;
import com.technortal.Hotel_Booking_System.entity.Middle_Class_room_Package;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class MiddleRoomPackageDao {
    private JdbcTemplate jdbcTemplate= DbConfig.getJdbcTemplate();

    public List<Middle_Class_room_Package> getAllPackage() {
        return jdbcTemplate.query(
                "SELECT * FROM middle_class_room_package",
                new BeanPropertyRowMapper<>(Middle_Class_room_Package.class)
        );
    }
}
