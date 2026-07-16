SELECT * FROM travel_ticker_booking_system.package;

CREATE TABLE normal_room_package (
	roomNo INT PRIMARY KEY,
    packageName VARCHAR(50) NOT NULL,
    checkIn INT NOT NULL,
    checkOut INT NOT NULL,
    price DECIMAL(10,2) NOT NULL
);