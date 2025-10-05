package com.songify.model.album.edit;

import java.time.LocalDate;

public record AlbumAddDto(String title,
                          Long artistId,
                          LocalDate releaseDate,
                          String genre) {
}
