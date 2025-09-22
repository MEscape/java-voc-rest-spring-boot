package com.rest.api.mvc.model.dto.user;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MetaDto {
    @NotNull(message = "LID should not be null")
    private int LID;

    @Pattern(regexp = "all|none|pupil|teacher|friend", message = "Visible should be one of: all, none, pupil, teacher, friend")
    private String visible = "all";

    private Date created;

    private String role;
}
