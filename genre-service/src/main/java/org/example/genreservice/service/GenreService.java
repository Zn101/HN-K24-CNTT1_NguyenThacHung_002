package org.example.genreservice.service;

import org.example.genreservice.dto.GenreRequest;
import org.example.genreservice.dto.GenreResponse;

import java.util.List;

public interface GenreService {

    GenreResponse getGenreById(Long id);

    List<GenreResponse> getAllGenres();

    GenreResponse createGenre(GenreRequest request);
}
