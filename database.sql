DROP DATABASE clinica;
CREATE DATABASE IF NOT EXISTS clinica;

USE clinica;

CREATE TABLE pacientes ( 
    id BIGINT AUTO_INCREMENT,
    nome VARCHAR(100),
    email VARCHAR(100),
    cpf BIGINT(11),
    idade INTEGER(2),
    endereco VARCHAR(30),
    problema VARCHAR(20),
    PRIMARY KEY( id )
);

CREATE TABLE medicos (
    id BIGINT AUTO_INCREMENT,
    nome VARCHAR(100),
    email VARCHAR(100),
    cpf BIGINT(11),
    idade INT(2),
    crm VARCHAR(20),
    telefone VARCHAR(15),

    PRIMARY KEY (id)
);

CREATE TABLE atendimentos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    medico_id BIGINT NOT NULL,
    paciente_id BIGINT NOT NULL,
    data DATETIME NOT NULL,

    FOREIGN KEY (medico_id) REFERENCES medicos(id),
    FOREIGN KEY (paciente_id) REFERENCES pacientes(id)
);

USE clinica;

DELIMITER $$

CREATE PROCEDURE sp_relatorio_atendimentos(
    IN data_inicio DATE,
    IN data_fim DATE
)
BEGIN
    SELECT
        a.id,
        m.nome AS medico,
        p.nome AS paciente,
        p.problema,
        a.data
    FROM atendimentos a
    INNER JOIN medicos m
        ON a.medico_id = m.id
    INNER JOIN pacientes p
        ON a.paciente_id = p.id
    WHERE a.data >= data_inicio
        AND a.data < DATE_ADD(data_fim, INTERVAL 1 DAY)
    ORDER BY a.data;
END $$

DELIMITER ;

CALL sp_relatorio_atendimentos(
    '2026-11-01',
    '2026-11-30'
);

INSERT INTO pacientes (nome, email, cpf, idade, endereco, problema)
VALUES
('Maria Oliveira', 'maria@teste.com', 12345678901, 28, 'Rua das Flores, 100', 'Enxaqueca'),
('Pedro Santos', 'pedro@teste.com', 23456789012, 35, 'Rua Central, 200', 'Hipertensao'),
('Ana Costa', 'ana@teste.com', 34567890123, 42, 'Rua Brasil, 300', 'Diabetes'),
('Lucas Almeida', 'lucas@teste.com', 45678901234, 19, 'Rua das Rosas, 400', 'Asma'),
('Julia Ferreira', 'julia@teste.com', 56789012345, 31, 'Rua Sao Paulo, 500', 'Ansiedade');

INSERT INTO medicos (nome, email, cpf, idade, crm, telefone)
VALUES
('Roberto Mendes', 'roberto@teste.com', 67890123456, 45, 'CRM23456', '11987654321'),
('Fernanda Lima', 'fernanda@teste.com', 78901234567, 38, 'CRM34567', '11987654322'),
('Mariana Souza', 'mariana@teste.com', 89012345678, 41, 'CRM45678', '11987654323');

INSERT INTO atendimentos (medico_id, paciente_id, data)
VALUES
(1, 2, '2026-10-15 08:00:00'),
(2, 3, '2026-10-20 09:30:00'),
(3, 4, '2026-11-01 10:00:00'),
(3, 5, '2026-11-05 11:30:00'),
(1, 5, '2026-11-10 14:00:00'),
(2, 1, '2026-11-15 15:00:00'),
(3, 2, '2026-11-20 16:30:00'),
(2, 3, '2026-11-30 23:59:00'),
(1, 4, '2026-12-01 08:00:00'),
(2, 5, '2026-12-03 09:30:00'),
(3, 1, '2026-12-05 10:00:00'),
(1, 1, '2026-12-06 14:30:00');

CALL sp_relatorio_atendimentos('2026-11-01', '2026-11-30');

SELECT * from pacientes;
SELECT * from medicos;
SELECT * from atendimentos;
