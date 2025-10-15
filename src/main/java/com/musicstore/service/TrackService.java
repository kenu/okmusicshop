package com.musicstore.service;

import com.musicstore.dto.TrackDto;
import com.musicstore.entity.Album;
import com.musicstore.entity.Genre;
import com.musicstore.entity.MediaType;
import com.musicstore.entity.Track;
import com.musicstore.repository.AlbumRepository;
import com.musicstore.repository.GenreRepository;
import com.musicstore.repository.TrackRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TrackService {

    private final TrackRepository trackRepository;
    private final AlbumRepository albumRepository;
    private final GenreRepository genreRepository;

    public List<TrackDto> getAllTracks() {
        return trackRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public TrackDto getTrackById(Long id) {
        Track track = trackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Track not found with id: " + id));
        return convertToDto(track);
    }

    public List<TrackDto> getTracksByAlbum(Long albumId) {
        return trackRepository.findByAlbumAlbumId(albumId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<TrackDto> getTracksByGenre(Long genreId) {
        return trackRepository.findByGenreGenreId(genreId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<TrackDto> searchTracksByName(String name) {
        return trackRepository.findByNameContainingIgnoreCase(name).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteTrack(Long id) {
        if (!trackRepository.existsById(id)) {
            throw new RuntimeException("Track not found with id: " + id);
        }
        trackRepository.deleteById(id);
    }

    private TrackDto convertToDto(Track track) {
        TrackDto.TrackDtoBuilder builder = TrackDto.builder()
                .trackId(track.getTrackId())
                .name(track.getName())
                .composer(track.getComposer())
                .milliseconds(track.getMilliseconds())
                .bytes(track.getBytes())
                .unitPrice(track.getUnitPrice());

        if (track.getAlbum() != null) {
            builder.albumId(track.getAlbum().getAlbumId())
                   .albumTitle(track.getAlbum().getTitle());
        }

        if (track.getGenre() != null) {
            builder.genreId(track.getGenre().getGenreId())
                   .genreName(track.getGenre().getName());
        }

        if (track.getMediaType() != null) {
            builder.mediaTypeId(track.getMediaType().getMediaTypeId())
                   .mediaTypeName(track.getMediaType().getName());
        }

        return builder.build();
    }
}
