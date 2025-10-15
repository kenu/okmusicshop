package com.musicstore.service;

import com.musicstore.dto.AlbumDto;
import com.musicstore.entity.Album;
import com.musicstore.entity.Artist;
import com.musicstore.repository.AlbumRepository;
import com.musicstore.repository.ArtistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AlbumService {

    private final AlbumRepository albumRepository;
    private final ArtistRepository artistRepository;

    public List<AlbumDto> getAllAlbums() {
        return albumRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public AlbumDto getAlbumById(Long id) {
        Album album = albumRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Album not found with id: " + id));
        return convertToDto(album);
    }

    public List<AlbumDto> getAlbumsByArtist(Long artistId) {
        return albumRepository.findByArtistArtistId(artistId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<AlbumDto> searchAlbumsByTitle(String title) {
        return albumRepository.findByTitleContainingIgnoreCase(title).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public AlbumDto createAlbum(AlbumDto albumDto) {
        Artist artist = artistRepository.findById(albumDto.getArtistId())
                .orElseThrow(() -> new RuntimeException("Artist not found with id: " + albumDto.getArtistId()));
        
        Album album = Album.builder()
                .title(albumDto.getTitle())
                .artist(artist)
                .build();
        Album savedAlbum = albumRepository.save(album);
        return convertToDto(savedAlbum);
    }

    @Transactional
    public AlbumDto updateAlbum(Long id, AlbumDto albumDto) {
        Album album = albumRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Album not found with id: " + id));
        
        album.setTitle(albumDto.getTitle());
        
        if (albumDto.getArtistId() != null) {
            Artist artist = artistRepository.findById(albumDto.getArtistId())
                    .orElseThrow(() -> new RuntimeException("Artist not found with id: " + albumDto.getArtistId()));
            album.setArtist(artist);
        }
        
        Album updatedAlbum = albumRepository.save(album);
        return convertToDto(updatedAlbum);
    }

    @Transactional
    public void deleteAlbum(Long id) {
        if (!albumRepository.existsById(id)) {
            throw new RuntimeException("Album not found with id: " + id);
        }
        albumRepository.deleteById(id);
    }

    private AlbumDto convertToDto(Album album) {
        return AlbumDto.builder()
                .albumId(album.getAlbumId())
                .title(album.getTitle())
                .artistId(album.getArtist().getArtistId())
                .artistName(album.getArtist().getName())
                .build();
    }
}
