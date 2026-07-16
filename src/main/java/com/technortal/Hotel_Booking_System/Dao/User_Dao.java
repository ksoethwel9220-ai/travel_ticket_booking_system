package com.technortal.Hotel_Booking_System.Dao;

import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import com.technortal.Hotel_Booking_System.DB.DbConfig;
import com.technortal.Hotel_Booking_System.entity.User;

//User Data access object
public class User_Dao {
	private JdbcTemplate jdbcTemplate = DbConfig.getJdbcTemplate();

	// select (connect with user and list)
	public List<User> getAllUser() {
		return jdbcTemplate.query("select* from user", new BeanPropertyRowMapper<>(User.class));
	}
}
