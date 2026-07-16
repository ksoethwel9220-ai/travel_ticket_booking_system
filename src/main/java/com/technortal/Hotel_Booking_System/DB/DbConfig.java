package com.technortal.Hotel_Booking_System.DB;

import org.springframework.jdbc.core.JdbcTemplate;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DbConfig {

	private static final JdbcTemplate jdbcTemplate;
	static {
		HikariConfig config = new HikariConfig();
		config.setJdbcUrl("jdbc:mysql://localhost:3306/travel_ticker_booking_system");
		config.setUsername("root");
		config.setPassword("aurora");
		config.setDriverClassName("com.mysql.cj.jdbc.Driver");
		HikariDataSource dataSource = new HikariDataSource(config);
		jdbcTemplate = new JdbcTemplate(dataSource);
		System.out.println("Connected to database.");
	}

	public static JdbcTemplate getJdbcTemplate() {
		return jdbcTemplate;
	}
}
