package com.rest.api.mvc.model.dto.common;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DictionaryDto {
    private int WID;

    @NotBlank(message = "word1 should not be null")
    private String word1;

    @NotBlank(message = "word2 should not be null")
    private String word2;

    @NotBlank(message = "LID1 should not be null")
    private int LID1;

    @NotBlank(message = "LID2 should not be null")
    private int LID2;
}
