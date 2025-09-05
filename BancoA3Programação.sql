create database db_projetoA3;
use db_projetoA3;
create table tb_usuario (
	nome varchar(40) not null primary key,
    senha varchar(10) not null,
    tipo varchar(20),
    preferencia_livro_1 varchar(35),
    preferencia_livro_2 varchar(35)
);

insert into tb_usuario (nome, tipo, senha)
	values ('admin', 'admin', 'admin');
    
select * from tb_usuario;

CREATE TABLE tb_livro (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    autor VARCHAR(255) NOT NULL,
    tipo VARCHAR(100) DEFAULT NULL
);

ALTER TABLE tb_livro
ADD COLUMN usuario_cadastro VARCHAR(100) NOT NULL;


select * from tb_livro