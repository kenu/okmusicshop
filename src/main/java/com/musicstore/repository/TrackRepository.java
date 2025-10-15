package com.musicstore.repository;

import com.musicstore.entity.Track;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrackRepository extends JpaRepository<Track, Long> {
    List<Track> findByAlbumAlbumId(Long albumId);
    List<Track> findByGenreGenreId(Long genreId);
    List<Track> findByNameContainingIgnoreCase(String name);
}
