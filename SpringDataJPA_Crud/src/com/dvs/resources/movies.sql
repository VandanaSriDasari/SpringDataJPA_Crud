 Drop database if exists jpamoviedb;
 
 create database jpamoviedb;
 
 use jpamoviedb;
 
 Drop table if exists movies;
 
 create table movies(
 id int not null AUTO_INCREMENT,
 movieName varchar(1000) not null, 
 primary key(id)
 );