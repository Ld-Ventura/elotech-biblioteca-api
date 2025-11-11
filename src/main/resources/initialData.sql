INSERT INTO CATEGORIA (ID, NOME)
VALUES (1, 'Ficção Científica'),
       (2, 'Fantasia'),
       (3, 'Romance'),
       (4, 'Suspense'),
       (5, 'Não-Ficção');

ALTER SEQUENCE SEQ_CATEGORIA RESTART WITH 6;

INSERT INTO USUARIO (ID, NOME, EMAIL, DATA_CADASTRO, TELEFONE)
VALUES (1, 'Alice Silva', 'alice.silva@email.com', '2023-10-01 10:00:00', '(11) 98765-4321'),
       (2, 'Bruno Costa', 'bruno.costa@email.com', '2023-10-05 14:30:00', '(21) 99876-5432'),
       (3, 'Carla Oliveira', 'carla.oliveira@email.com', '2023-10-10 09:15:00', '(31) 97654-3210');

ALTER SEQUENCE SEQ_USUARIO RESTART WITH 4;

INSERT INTO LIVRO (ID, TITULO, AUTOR, ISBN, DATA_PUBLICACAO, STATUS, FK_CATEGORIA)
VALUES (1, 'Duna', 'Frank Herbert', 9788576570138, '1965-08-01', 'DISPONIVEL', 1),
       (2, 'O Senhor dos Anéis: A Sociedade do Anel', 'J.R.R. Tolkien', 9788599296036, '1954-07-29', 'DISPONIVEL', 2),
       (3, 'Orgulho e Preconceito', 'Jane Austen', 9788537807890, '1813-01-28', 'INDISPONIVEL', 3),
       (4, 'A Garota do Trem', 'Paula Hawkins', 9788551000010, '2015-01-13', 'DISPONIVEL', 4),
       (5, 'Sapiens: Uma Breve História da Humanidade', 'Yuval Noah Harari', 9788535925055, '2011-01-01','DISPONIVEL',  5),
       (6, 'Neuromancer', 'William Gibson', 9788531901724, '1984-07-01', 'DISPONIVEL',  1);

ALTER SEQUENCE SEQ_LIVRO RESTART WITH 7;

INSERT INTO EMPRESTIMO (ID, FK_USUARIO, FK_LIVRO, DATA_EMPRESTIMO, DATA_DEVOLUCAO, STATUS)
VALUES (1, 1, 1, '2025-01-20', '2024-02-04', 'ENTREGUE'),
       (2, 2, 3, '2025-10-02', '2025-11-01', 'ATRASADO'),
       (3, 3, 6, '2025-11-05', '2025-12-04', 'ABERTO');

ALTER SEQUENCE SEQ_EMPRESTIMO RESTART WITH 4;

INSERT INTO CATEGORIA (ID, NOME)
VALUES (6, 'Biografia'),
       (7, 'Poesia'),
       (8, 'História'),
       (9, 'Autoajuda'),
       (0, 'Indefinida');

ALTER SEQUENCE SEQ_CATEGORIA RESTART WITH 10;

INSERT INTO USUARIO (ID, NOME, EMAIL, DATA_CADASTRO, TELEFONE)
VALUES (4, 'Daniel Pereira', 'daniel.pereira@email.com', '2024-01-15 11:20:00', '(41) 96543-2109'),
       (5, 'Elisa Santos', 'elisa.santos@email.com', '2024-02-20 15:00:00', '(51) 95432-1098'),
       (6, 'Felipe Rocha', 'felipe.rocha@email.com', '2024-03-01 08:45:00', '(61) 94321-0987'),
       (7, 'Giovana Lima', 'giovana.lima@email.com', '2024-04-10 16:30:00', '(71) 93210-9876'),
       (8, 'Henrique Alves', 'henrique.alves@email.com', '2024-05-05 12:00:00', '(81) 92109-8765');

ALTER SEQUENCE SEQ_USUARIO RESTART WITH 9;

INSERT INTO LIVRO (ID, TITULO, AUTOR, ISBN, DATA_PUBLICACAO, STATUS, FK_CATEGORIA)
VALUES (7, '1984', 'George Orwell', 9788535914844, '1949-06-08', 'INDISPONIVEL', 1),
       (8, 'O Hobbit', 'J.R.R. Tolkien', 9788578270691, '1937-09-21', 'INDISPONIVEL', 2),
       (9, 'Cem Anos de Solidão', 'Gabriel García Márquez', 9788501012552, '1967-05-30', 'DISPONIVEL', 3),
       (10, 'O Código Da Vinci', 'Dan Brown', 9788575421121, '2003-03-18', 'INDISPONIVEL', 4),
       (11, 'Uma Breve História do Tempo', 'Stephen Hawking', 9788532507914, '1988-04-01', 'DISPONIVEL', 5),
       (12, 'Steve Jobs: A Biografia', 'Walter Isaacson', 9788535919450, '2011-10-24', 'DISPONIVEL', 6),
       (13, 'Antologia Poética', 'Carlos Drummond de Andrade', 9788501025552, '1962-01-01', 'INDISPONIVEL', 7),
       (14, 'Guerra e Paz', 'Liev Tolstói', 9788535909819, '1869-01-01', 'DISPONIVEL', 8),
       (15, 'O Poder do Hábito', 'Charles Duhigg', 9788539004247, '2012-02-28', 'DISPONIVEL', 9);

ALTER SEQUENCE SEQ_LIVRO RESTART WITH 16;

INSERT INTO EMPRESTIMO (ID, FK_USUARIO, FK_LIVRO, DATA_EMPRESTIMO, DATA_DEVOLUCAO, STATUS)
VALUES (4, 4, 7, '2025-11-08', '2025-11-20', 'ABERTO'),
       (5, 5, 10, '2025-11-09', '2025-11-25', 'ABERTO');

INSERT INTO EMPRESTIMO (ID, FK_USUARIO, FK_LIVRO, DATA_EMPRESTIMO, DATA_DEVOLUCAO, STATUS)
VALUES (6, 6, 11, '2025-09-01', '2025-09-15', 'ENTREGUE'),
       (7, 7, 12, '2025-10-20', '2025-11-05', 'ENTREGUE');

INSERT INTO EMPRESTIMO (ID, FK_USUARIO, FK_LIVRO, DATA_EMPRESTIMO, DATA_DEVOLUCAO, STATUS)
VALUES (8, 8, 8, '2025-10-01', '2025-10-15', 'ATRASADO'),
       (9, 4, 13, '2025-09-15', '2025-10-02', 'ATRASADO');

ALTER SEQUENCE SEQ_EMPRESTIMO RESTART WITH 10;