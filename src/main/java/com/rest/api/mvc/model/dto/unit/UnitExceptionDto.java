package com.rest.api.mvc.model.dto.unit;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UnitExceptionDto {
    @Pattern(regexp = "all|none|pupil|teacher|friend", message = "Editable should be one of: all, none, pupil, teacher, friend")
    private String editable;

    @Pattern(regexp = "all|none|pupil|teacher|friend", message = "Visible should be one of: all, none, pupil, teacher, friend")
    private String visible;

    @Pattern(regexp = "A1|A2|B1|B2|C1|C2", message = "Difficulty should be one of: A1, A2, B1, B2, C1, C2")
    @NotBlank(message = "Difficulty should not be null")
    private String difficulty;
}
