package com.musicstore.service;

import com.musicstore.dto.ArtistDto;
import com.musicstore.entity.Artist;
import com.musicstore.repository.ArtistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ArtistService {

    private final ArtistRepository artistRepository;

    public List<ArtistDto> getAllArtists() {
        return artistRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public ArtistDto getArtistById(Long id) {
        Artist artist = artistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artist not found with id: " + id));
        return convertToDto(artist);
    }

    public List<ArtistDto> searchArtistsByName(String name) {
        return artistRepository.findByNameContainingIgnoreCase(name).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public ArtistDto createArtist(ArtistDto artistDto) {
        Artist artist = Artist.builder()
                .name(artistDto.getName())
                .build();
        Artist savedArtist = artistRepository.save(artist);
        return convertToDto(savedArtist);
    }

    @Transactional
    public ArtistDto updateArtist(Long id, ArtistDto artistDto) {
        Artist artist = artistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artist not found with id: " + id));
        artist.setName(artistDto.getName());
        Artist updatedArtist = artistRepository.save(artist);
        return convertToDto(updatedArtist);
    }

    @Transactional
    public void deleteArtist(Long id) {
        if (!artistRepository.existsById(id)) {
            throw new RuntimeException("Artist not found with id: " + id);
        }
        artistRepository.deleteById(id);
    }

    private ArtistDto convertToDto(Artist artist) {
        return ArtistDto.builder()
                .artistId(artist.getArtistId())
                .name(artist.getName())
                .build();
    }
}
