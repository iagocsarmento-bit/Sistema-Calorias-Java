create table pratos(
id int auto_increment primary key,
nome varchar(100),
calorias double
);

select * from pratos;
select * from pratos where calorias <= 100;

select avg(calorias) AS media_calorias from pratos;

select * from pratos order by calorias desc;

select * from pratos where nome like '%frango%';


