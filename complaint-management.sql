CREATE DATABASE complaint_management;
USE complaint_management;

CREATE TABLE users(
user_id INT auto_increment PRIMARY KEY,
name varchar(100) NOT NULL,
email varchar(100) unique NOT NULL,
password varchar(100) NOT NULL,
role varchar(20) default 'USER',
created_at timestamp default current_timestamp);