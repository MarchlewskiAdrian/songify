-- Czyszczenie tabel (opcjonalnie)
TRUNCATE TABLE song RESTART IDENTITY CASCADE;
TRUNCATE TABLE album RESTART IDENTITY CASCADE;
TRUNCATE TABLE artist RESTART IDENTITY CASCADE;

-- Dodajemy artystów (4 różne)
INSERT INTO artist (nickname, first_name, last_name, origin)
VALUES ('beatmaster', 'John', 'Doe', 'USA'),
       ('melodyqueen', 'Anna', 'Smith', 'UK'),
       ('rhythmguru', 'Carlos', 'Lopez', 'Spain'),
       ('soundwave', 'Lena', 'Kowalska', 'Poland');

-- Dodajemy albumy (różna liczba albumów na artystę)

-- Pobierz id artystów do zmiennych tymczasowych (PostgreSQL nie ma zmiennych w plikach SQL, więc trzeba odczytać ręcznie albo w skrypcie)

-- Zakładając, że artystów są w kolejności id od 1 do 4:

INSERT INTO album (title, artist_id, release_date, genre)
VALUES
-- Artysta 1 - 3 albumy
('First Beats', 1, '2020-01-01', 'Pop'),
('Deep Sounds', 1, '2021-06-15', 'Electronic'),
('Night Vibes', 1, '2022-03-20', 'Dance'),

-- Artysta 2 - 2 albumy
('Melody Sunrise', 2, '2019-05-10', 'Pop'),
('Queen’s Anthem', 2, '2020-11-22', 'Pop'),

-- Artysta 3 - 1 albumEntity
('Rhythm City', 3, '2018-09-05', 'Hip-Hop'),

-- Artysta 4 - 3 albumy
('Soundwave Origins', 4, '2017-07-07', 'Rock'),
('Echo Chamber', 4, '2019-03-19', 'Alternative'),
('Polish Nights', 4, '2021-12-25', 'Indie');

-- Dodajemy piosenki (różna liczba na albumEntity)

-- Zakładamy, że albumy mają id od 1 wzwyż w kolejności insertów powyżej

INSERT INTO song (title, artist_id, album_id)
VALUES
-- Album 1 (artysta 1)
('Beat One', 1, 1),
('Beat Two', 1, 1),
('Beat Three', 1, 1),

-- Album 2 (artysta 1)
('Deep Dive', 1, 2),
('Underwater', 1, 2),

-- Album 3 (artysta 1)
('Nightfall', 1, 3),
('Vibe Up', 1, 3),
('Dark Room', 1, 3),
('Last Dance', 1, 3),

-- Album 4 (artysta 2)
('Sunrise Melody', 2, 4),

-- Album 5 (artysta 2)
('Anthem One', 2, 5),
('Anthem Two', 2, 5),
('Anthem Three', 2, 5),

-- Album 6 (artysta 3)
('City Lights', 3, 6),

-- Album 7 (artysta 4)
('Origins Track', 4, 7),
('Beginning', 4, 7),

-- Album 8 (artysta 4)
('Echo One', 4, 8),

-- Album 9 (artysta 4)
('Night Indie', 4, 9),
('Late Polish', 4, 9),
('Midnight Song', 4, 9);
