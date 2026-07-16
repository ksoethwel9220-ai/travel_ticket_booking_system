package com.technortal.Hotel_Booking_System.Dao;

import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import com.technortal.Hotel_Booking_System.DB.DbConfig;
import com.technortal.Hotel_Booking_System.entity.Add_Middle_Class_Package;

public class AddMiddleClassPackageDao {
	private JdbcTemplate jdbcTemplate = DbConfig.getJdbcTemplate();

	public List<Add_Middle_Class_Package> getAllPackage() {
		return jdbcTemplate.query("SELECT * FROM add_middle_room_package",
				new BeanPropertyRowMapper<>(Add_Middle_Class_Package.class));
	}

	public void insertMiddleClassPackage(Add_Middle_Class_Package add_middle_class_package) {
		jdbcTemplate.update(
				"insert into middle_room_package (roomNo,packageName, checkIn, checkOut, price) values (?,?,?,?,?)",
				add_middle_class_package.getRoomNo(), add_middle_class_package.getPackageName(),
				add_middle_class_package.getCheckIn(), add_middle_class_package.getCheckOut(),
				add_middle_class_package.getPrice());
	}
}
