package com.songify.exception;

public class SongAlreadyAssignedToAlbum extends RuntimeException {
    public SongAlreadyAssignedToAlbum(String message) {
        super(message);
    }
}
