package com.rest.api.mvc.model.dto.unit;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UnitStatsDto {
    private int clicked;

    private int favourite;

    private int like;

    private int dislike;

    private float score;

    private long playtime;
}
