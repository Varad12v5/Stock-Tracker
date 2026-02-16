package com.example.stocktracker.exception;

public class FavoriteAlreadyExistException extends RuntimeException {
    public FavoriteAlreadyExistException(String message) {
        super("Symbol Already saved as Favorite" + message);
    }
}
