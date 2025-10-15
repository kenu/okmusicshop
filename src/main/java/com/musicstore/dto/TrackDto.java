package com.musicstore.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrackDto {
    private Long trackId;
    private String name;
    private Long albumId;
    private String albumTitle;
    private Long genreId;
    private String genreName;
    private Long mediaTypeId;
    private String mediaTypeName;
    private String composer;
    private Integer milliseconds;
    private Long bytes;
    private BigDecimal unitPrice;
}
