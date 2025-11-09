create table perfil (
	id int not null primary key identity(1, 1),
	nome varchar(150) null
);

create table usuario (
	id uniqueidentifier primary key,
    nome varchar(150) not null,
    email varchar(50) not null,
    senha varchar(10) not null,
    ativo tinyint not null default 1,
    id_perfil int not null foreign key references perfil (id)
);

create table curso(
	id uniqueidentifier primary key,
	nome varchar(30) not null
);

create table avaliacao(
	id uniqueidentifier primary key,
	descricao varchar(150) not null,
	id_curso uniqueidentifier not null foreign key references curso (id),
	id_aluno uniqueidentifier not null foreign key references usuario (id),
	data_criacao datetime not null default current_timestamp,
	is_urgente tinyint default 0,
	nota tinyint
);