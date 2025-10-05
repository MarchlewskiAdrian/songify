package com.songify.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
class SongErrorHandler {

    @ResponseBody
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(SongNotFoundException.class)
    public SongDeleteError handleException(SongNotFoundException e) {
        return new SongDeleteError(HttpStatus.NOT_FOUND.value(), e.getMessage());
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler({
            ArtistNotFoundException.class,
            AlbumNotFoundException.class,
            SongAlreadyAssignedToAlbum.class})
    public SongEditError handleException(RuntimeException e) {
        return new SongEditError(HttpStatus.BAD_REQUEST.value(), e.getMessage());
    }
}
