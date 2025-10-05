DROP TABLE artist;
CREATE TABLE IF NOT EXISTS artist
(
    id         BIGSERIAL PRIMARY KEY,
    nickname   VARCHAR(255) NOT NULL,
    first_name VARCHAR(255) NOT NULL,
    last_name  VARCHAR(255) NOT NULL,
    origin     VARCHAR(255) NOT NULL

);
DROP TABLE album;
CREATE TABLE IF NOT EXISTS album
(
    id           BIGSERIAL PRIMARY KEY,
    title        VARCHAR(255) NOT NULL,
    artist_id    BIGINT       NOT NULL,
    release_date DATE,
    genre        VARCHAR(255),
    CONSTRAINT fk_album_artist FOREIGN KEY (artist_id) REFERENCES artist (id)
);


DROP TABLE song;

CREATE TABLE IF NOT EXISTS song
(
    id        BIGSERIAL PRIMARY KEY,
    title     VARCHAR(255) NOT NULL,
    artist_id BIGINT       NOT NULL,
    album_id  BIGINT       NULL,
    CONSTRAINT fk_song_artist FOREIGN KEY (artist_id) REFERENCES artist (id),
    CONSTRAINT fk_song_album FOREIGN KEY (album_id) REFERENCES album (id)
);
