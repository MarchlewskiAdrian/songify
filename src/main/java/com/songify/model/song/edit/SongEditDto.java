package com.songify.model.song.edit;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@NotNull(message = "Song can not be null")
public record SongEditDto(

        @NotEmpty(message = "Title can not be empty")
        String title,

        @NotNull(message = "Artist id can not be null")
        Long artistId,

        Long albumId
) {
}
