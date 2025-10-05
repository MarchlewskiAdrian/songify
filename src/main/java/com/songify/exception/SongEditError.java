package com.songify.exception;

public record SongEditError(Integer statusCode,
                            String message) {

}
