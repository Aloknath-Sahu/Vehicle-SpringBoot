CREATE DATABASE vehicle_management_db;
USE vehicle_management_db;
create table vehicles(vehicle_id int primary key AUTO_INCREMENT, brand varchar(100) not null, model varchar(100) not null, vehicle_type varchar(50), fuel_type varchar(50), manufacturing_year int, price decimal(12,2), registration_number varchar(20) unique);
insert into vehicles(vehicle_id, brand, model, vehicle_type, fuel_type, manufacturing_year, price, registration_number) values (1, 'Hyundai', 'Creta', 'SUV', 'Petrol', 2025, 1500000, 'MH01AB1234'), (2, 'Tata','Nexon','SUV','Diesel',2024,1200000,'MH02CD5678'), (3, 'Maruti','Swift','Hatchback','Petrol',2023,800000,'MH03EF9012'), (4, 'Honda','City','Sedan','Petrol',2025,1400000,'MH04GH3456'), (5, 'Mahindra','Thar','SUV','Diesel',2024,1800000,'MH05IJ7890');
SELECT * FROM vehicles;
