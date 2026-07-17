package com.technortal.Hotel_Booking_System.Dao;

import com.technortal.Hotel_Booking_System.DB.DbConfig;
import com.technortal.Hotel_Booking_System.entity.Add_Normal_Package;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class AddNormalPackageDao {
    private JdbcTemplate jdbcTemplate= DbConfig.getJdbcTemplate();

    public List<Add_Normal_Package> getAllPackage() {
        return jdbcTemplate.query(
                "SELECT * FROM add_normal_room_package",
                new BeanPropertyRowMapper<>(Add_Normal_Package.class)
        );
    }

    public void insertNormalPackage(Add_Normal_Package add_normal_package) {
        jdbcTemplate.update(
                "insert into normal_room_package (room_no,package_name, check_in, check_out, price) values (?,?,?,?,?)",
                add_normal_package.getRoomNo(),
                add_normal_package.getPackageName(),
                add_normal_package.getCheckIn(),
                add_normal_package.getCheckOut(),
                add_normal_package.getPrice()
        );
    }
}