package com.technortal.Hotel_Booking_System.Dao;

import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import com.technortal.Hotel_Booking_System.DB.DbConfig;
import com.technortal.Hotel_Booking_System.entity.Add_Luxury_Package;

public class AddLuxuryPackageDao {
	private JdbcTemplate jdbcTemplate = DbConfig.getJdbcTemplate();

	public List<Add_Luxury_Package> getAllPackage() {
		return jdbcTemplate.query("SELECT * FROM add_luxury_room_package",
				new BeanPropertyRowMapper<>(Add_Luxury_Package.class));
	}

	public void insertLuxuryPackage(Add_Luxury_Package add_luxury_package) {
		jdbcTemplate.update(
				"insert into luxury_room_package (room_no,package_name, check_in, check_out, price) values (?,?,?,?,?)",
				add_luxury_package.getRoomNo(), add_luxury_package.getPackageName(), add_luxury_package.getCheckIn(),
				add_luxury_package.getCheckOut(), add_luxury_package.getPrice());

	}
}