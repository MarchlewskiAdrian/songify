package com.songify.exception;

public record GeneralError(Integer statusCode, String message) {
}
