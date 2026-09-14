package org.example.genreservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.genreservice.dto.GenreRequest;
import org.example.genreservice.dto.GenreResponse;
import org.example.genreservice.entity.Genre;
import org.example.genreservice.exception.GenreNotFoundException;
import org.example.genreservice.repository.GenreRepository;
import org.example.genreservice.service.GenreService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;

    @Override
    @Transactional(readOnly = true)
    public GenreResponse getGenreById(Long id) {
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new GenreNotFoundException(id));
        return GenreResponse.fromEntity(genre);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GenreResponse> getAllGenres() {
        return genreRepository.findAll().stream()
                .map(GenreResponse::fromEntity)
                .toList();
    }

    @Override
    @Transactional
    public GenreResponse createGenre(GenreRequest request) {
        Genre genre = Genre.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();
        Genre saved = genreRepository.save(genre);
        return GenreResponse.fromEntity(saved);
    }
}
