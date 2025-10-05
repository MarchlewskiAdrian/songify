package com.songify.model.song.edit;

import jakarta.validation.constraints.NotNull;

public record SongAssignToAlbumDto(
        @NotNull(message = "Album id cannot be null")
        Long albumId) {
}
