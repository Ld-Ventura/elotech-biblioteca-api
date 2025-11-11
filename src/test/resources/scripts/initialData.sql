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
       (3, 3, 6, '2025-10-05', '2025-11-04', 'ABERTO');

ALTER SEQUENCE SEQ_EMPRESTIMO RESTART WITH 4;