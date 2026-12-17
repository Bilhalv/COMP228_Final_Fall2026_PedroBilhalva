CREATE DATABASE IF NOT EXISTS vehicle_service_db;
USE vehicle_service_db;

CREATE TABLE IF NOT EXISTS customer (
    customer_id  VARCHAR(20)  NOT NULL,
    name         VARCHAR(100) NOT NULL,
    phone_number VARCHAR(20)  NOT NULL,
    PRIMARY KEY (customer_id)
);

CREATE TABLE IF NOT EXISTS vehicle (
    vehicle_registration VARCHAR(20)  NOT NULL,
    vehicle_model        VARCHAR(100) NOT NULL,
    PRIMARY KEY (vehicle_registration)
);

CREATE TABLE IF NOT EXISTS service_booking (
    booking_id           INT AUTO_INCREMENT PRIMARY KEY,
    customer_id          VARCHAR(20)  NOT NULL,
    vehicle_registration VARCHAR(20)  NOT NULL,
    service_type         VARCHAR(50)  NOT NULL,
    appointment_date     DATE         NOT NULL,
    appointment_time     VARCHAR(10)  NOT NULL,
    CONSTRAINT fk_booking_customer
        FOREIGN KEY (customer_id) REFERENCES customer(customer_id),
    CONSTRAINT fk_booking_vehicle
        FOREIGN KEY (vehicle_registration) REFERENCES vehicle(vehicle_registration)
);
