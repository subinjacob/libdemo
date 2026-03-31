-- Insert sample authors
INSERT INTO author (author_id, name) VALUES (1, 'J.K. Rowling');
INSERT INTO author (author_id, name) VALUES (2, 'George R.R. Martin');
INSERT INTO author (author_id, name) VALUES (3, 'J.R.R. Tolkien');

-- Insert sample books
INSERT INTO book (id, title, author_id) VALUES (1, 'Harry Potter and the Philosophers Stone', 1);
INSERT INTO book (id, title, author_id) VALUES (2, 'Harry Potter and the Chamber of Secrets', 1);
INSERT INTO book (id, title, author_id) VALUES (3, 'Harry Potter and the Prisoner of Azkaban', 1);
INSERT INTO book (id, title, author_id) VALUES (4, 'A Game of Thrones', 2);
INSERT INTO book (id, title, author_id) VALUES (5, 'A Clash of Kings', 2);
INSERT INTO book (id, title, author_id) VALUES (6, 'The Hobbit', 3);
INSERT INTO book (id, title, author_id) VALUES (7, 'The Fellowship of the Ring', 3);

-- Reset sequences to avoid primary key conflicts
ALTER TABLE author ALTER COLUMN author_id RESTART WITH 4;
ALTER TABLE book ALTER COLUMN id RESTART WITH 8;
