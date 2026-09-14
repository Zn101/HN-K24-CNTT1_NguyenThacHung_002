package org.example.genreservice.config;

import lombok.RequiredArgsConstructor;
import org.example.genreservice.entity.Genre;
import org.example.genreservice.repository.GenreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

// Chỉ để tiện test API GET /api/genres/{id} ngay sau khi service khởi động.
// Không ảnh hưởng tới yêu cầu kiến trúc; có thể xoá nếu không cần seed data.
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final GenreRepository genreRepository;

    @Override
    public void run(String... args) {
        if (genreRepository.count() == 0) {
            genreRepository.saveAll(List.of(
                    Genre.builder().name("Hành động").description("Phim hành động, gay cấn").build(),
                    Genre.builder().name("Hài").description("Phim hài hước, giải trí").build(),
                    Genre.builder().name("Kinh dị").description("Phim kinh dị, hồi hộp").build()
            ));
        }
    }
}
