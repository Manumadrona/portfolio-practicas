DROP DATABASE IF EXISTS veterinario;
CREATE DATABASE IF NOT EXISTS veterinario;
USE veterinario;

create table if not exists clientes(
cod_cliente int unsigned auto_increment primary key, 
dni char(9) unique not null, 
nombre varchar(50) not null, 
apellido1 varchar(100) not null, 
apellido2 varchar(100), 
direccion varchar(200), 
telefono char(9)
); 
create table if not exists mascotas(
num_id int unsigned auto_increment primary key, 
nombre varchar(50), 
especie varchar(100) not null, 
raza varchar(100) not null, 
peso decimal(6,2) not null, 
fecha_nacimiento date not null, 
cod_cliente int unsigned , 
constraint fk_cod_cliente_mascotas_clientes foreign key (cod_cliente ) references clientes(cod_cliente ) on update cascade on delete cascade
); 

create table if not exists veterinarios(
num_colegiado int unsigned auto_increment primary key, 
nombre varchar(50) not null, 
apellido_1 varchar(100) not null, 
apellido_2 varchar(100),  
especialidad varchar(200) not null
); 
create table if not exists atiende(
num_id int unsigned, 
num_colegiado int unsigned, 
fecha datetime, 
motivo text, 
diagnostico text, 
 primary key ( num_id, num_colegiado, fecha ), 
 constraint fk_num_id_atiende_mascotas foreign key (num_id) references mascotas(num_id) on update cascade on delete restrict, 
 constraint fk_num_colegiado_atiende_veterinario foreign key (num_colegiado) references veterinarios(num_colegiado) on update cascade on delete restrict
 
); 
