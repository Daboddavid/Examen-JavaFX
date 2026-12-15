CREATE DATABASE tienda_mascotas;
USE tienda_mascotas;

create table productos (
id int primary key auto_increment,
nombre varchar(50) not null,
especie varchar(50) not null,
precio int not null,
stock int not null,
categoria varchar(20) not null,
peso_kg double,
tamano varchar(20)
);

insert into productos(nombre, especie,precio,stock,categoria,peso_kg,tamano)
values('Dog Chow Adulto', 'Canino', 32990, 8, 'Alimento', 15.0, null );

insert into productos(nombre, especie,precio,stock,categoria,peso_kg,tamano)
values ('Royal canin Indoor', 'Felino', 25990, 15, 'Alimento', 15.0, null);

insert into productos(nombre, especie,precio,stock,categoria,peso_kg,tamano)
values ('Churu', 'Felino', 2990, 27, 'Alimento', 0.056, null);

insert into productos(nombre, especie,precio,stock,categoria,peso_kg,tamano)
values ('Correa', 'Canino', 6990, 20, 'Accesorios', null, 'Grande');

insert into productos(nombre, especie,precio,stock,categoria,peso_kg,tamano)
values ('Rascador', 'Felino', 15990, 5, 'Accesorios', null, 'Grande');

insert into productos(nombre, especie,precio,stock,categoria,peso_kg,tamano)
values('Plato de comida', 'Ambos', 3990, 20, 'Accesorios', null, 'Pequeño');

insert into productos(nombre, especie,precio,stock,categoria,peso_kg,tamano)
values('Pro Plan Adulto', 'Felino', 22990, 12, 'Alimento', 3.0, null);

select * from productos;