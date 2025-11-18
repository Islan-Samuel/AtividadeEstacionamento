CREATE DATABASE sistemaestacionamento;

USE sistemaestacionamento;

CREATE table IF NOT exists tbl_carros(id_placa smallint auto_increment primary key,
modelo_carro varchar(50) not null, dono_carro char(22));

show tables;