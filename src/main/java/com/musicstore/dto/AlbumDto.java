package com.musicstore.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlbumDto {
    private Long albumId;
    private String title;
    private Long artistId;
    private String artistName;
}
