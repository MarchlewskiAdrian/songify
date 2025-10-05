package com.songify.exception;

public record SongDeleteError(Integer statusCode,
                              String message) {
}
