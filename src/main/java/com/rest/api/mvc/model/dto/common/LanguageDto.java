package com.rest.api.mvc.model.dto.common;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import com.rest.api.mvc.model.validation.LanguageValidationGroup;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LanguageDto {
    @Min(value = 1, message = "Lid should be greater than or equal to 1", groups = LanguageValidationGroup.class)
    @Max(value = 3, message = "Lid should be less than or equal to 3", groups = LanguageValidationGroup.class)
    private int LID;

    @NotBlank(message = "Language name should not be null")
    private String language;

    private String label;

    @NotBlank(message = "Language code should not be null")
    private String code;
}
