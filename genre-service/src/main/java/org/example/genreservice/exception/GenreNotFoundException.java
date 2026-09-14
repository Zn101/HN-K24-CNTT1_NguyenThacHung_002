package org.example.genreservice.exception;

public class GenreNotFoundException extends RuntimeException {

    public GenreNotFoundException(Long id) {
        super("Genre không tồn tại với id: " + id);
    }
}
