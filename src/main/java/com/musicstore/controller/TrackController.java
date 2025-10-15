package com.musicstore.controller;

import com.musicstore.dto.TrackDto;
import com.musicstore.service.TrackService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tracks")
@RequiredArgsConstructor
public class TrackController {

    private final TrackService trackService;

    @GetMapping
    public ResponseEntity<List<TrackDto>> getAllTracks() {
        List<TrackDto> tracks = trackService.getAllTracks();
        return ResponseEntity.ok(tracks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrackDto> getTrackById(@PathVariable Long id) {
        TrackDto track = trackService.getTrackById(id);
        return ResponseEntity.ok(track);
    }

    @GetMapping("/album/{albumId}")
    public ResponseEntity<List<TrackDto>> getTracksByAlbum(@PathVariable Long albumId) {
        List<TrackDto> tracks = trackService.getTracksByAlbum(albumId);
        return ResponseEntity.ok(tracks);
    }

    @GetMapping("/genre/{genreId}")
    public ResponseEntity<List<TrackDto>> getTracksByGenre(@PathVariable Long genreId) {
        List<TrackDto> tracks = trackService.getTracksByGenre(genreId);
        return ResponseEntity.ok(tracks);
    }

    @GetMapping("/search")
    public ResponseEntity<List<TrackDto>> searchTracks(@RequestParam String name) {
        List<TrackDto> tracks = trackService.searchTracksByName(name);
        return ResponseEntity.ok(tracks);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrack(@PathVariable Long id) {
        trackService.deleteTrack(id);
        return ResponseEntity.noContent().build();
    }
}
