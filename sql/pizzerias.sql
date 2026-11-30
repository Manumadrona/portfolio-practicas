drop database if  exists pizzeria; 
create database if not exists pizzeria; 
use pizzeria; 

create table if not exists provincias (
id_provincias int unsigned auto_increment  primary key, 
nombre varchar(100) not null
); 

create table if not exists categorias (
id_categorias  int unsigned auto_increment  primary key, 
nombre varchar (50)
); 

create table if not exists productos (
id_productos  int unsigned auto_increment  primary key, 
nombre varchar(50) not null, 
descripcion text, 
precio double(5,2), 
tipo enum('p', 'b', 'h') not null
); 
create table if not exists pizzas(
id_pizzas int unsigned primary key, 
id_categorias  int unsigned not null, 
constraint fk_id_pizza_pizzas_productos foreign key(id_pizzas) references productos(id_productos) on update cascade on delete cascade, 
constraint fk_id_categorias_pizzas_categorias foreign key(id_categorias) references categorias(id_categorias) on update cascade on delete restrict
); 

create table if not exists localidades(
id_localidad int unsigned auto_increment primary key, 
nombre varchar(50) not null, 
cp char(5) not null, 
id_provincias int unsigned not null , 
constraint fk_id_provincias_localidades_provincias foreign key (id_provincias) references provincias(id_provincias) on update cascade on delete cascade 
);

create table if not exists tiendas(
id_tienda int unsigned auto_increment primary key , 
direccion varchar(200) not null, 
id_localidad int unsigned not null, 
constraint fk_id_localidad_tiendas_localidades foreign key (id_localidad) references localidades(id_localidad) on update cascade on delete restrict
);

create table if not exists empleados(
id_empleado int unsigned auto_increment primary key, 
nif char(9) not null unique, 
nombre varchar(50) not null, 
apellido1 varchar(100) not null, 
apellido2 varchar(100) not null,
telefono char(9) not null, 
tipo_empleado enum ('c','r') not null, 
id_tienda int unsigned not null, 
constraint fk_id_tienda_empleados_tiendas foreign key (id_tienda) references tiendas(id_tienda) on update cascade on delete restrict

);  

create table if not exists repartidores(
id_repartidor int unsigned primary key , 
constraint fk_id_repartidor_repartidores_empleados foreign key (id_repartidor) references empleados(id_empleado) on update cascade on delete cascade
); 

create table if not exists clientes(
id_cliente int unsigned auto_increment primary key, 
nombre varchar(50) not null, 
apellido1 varchar(100) not null, 
apellido2 varchar(100) not null, 
direccion varchar(200) not null, 
email varchar(150), 
telefono char(9), 
id_localidad int unsigned not null, 
constraint fk_id_localidad_clientes_localidades foreign key(id_localidad) references localidades (id_localidad) on update cascade on delete restrict
);



create table if not exists pedidos(
id_pedido int unsigned auto_increment primary key, 
fecha_hora datetime not null, 
tipo_pedido enum('d','t') not null,
id_tienda int unsigned not null, 
id_cliente int unsigned not null, 
constraint fk_id_tienda_pedidos_tiendas foreign key(id_tienda) references tiendas(id_tienda) on update cascade on delete restrict, 
constraint fk_id_cliente_pedidos_clientes foreign key(id_cliente) references clientes(id_cliente) on update cascade on delete cascade
); 
create table if not exists ped_domicilio(
id_pedido int unsigned auto_increment primary key, 
id_repartidor int unsigned not null, 
fecha_hora datetime, 
constraint fk_id_pedido_ped_domicilio foreign key(id_pedido) references pedidos(id_pedido) on update cascade on delete cascade,
constraint fk_id_repartidor_ped_domicilio foreign key(id_repartidor) references repartidores(id_repartidor) on update cascade on delete cascade
); 
create table if not exists contiene(
id_pedido int unsigned , 
id_productos int unsigned , 
precio double(6,2) not null, 
cantidad smallint unsigned not null, 
primary key(id_pedido, id_productos ), 
constraint fk_id_pedido_contiene_pedidos foreign key(id_pedido) references pedidos(id_pedido) on update cascade on delete cascade, 
constraint fk_id_productos_contiene_productos foreign key(id_productos) references productos(id_productos) on update cascade on delete cascade
); 

