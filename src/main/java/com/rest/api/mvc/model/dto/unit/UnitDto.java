package com.rest.api.mvc.model.dto.unit;

import com.rest.api.mvc.model.dto.common.KeywordDto;
import com.rest.api.mvc.model.dto.common.LanguageDto;
import com.rest.api.mvc.model.dto.user.UserDto;
import com.rest.api.mvc.model.validation.LanguageValidationGroup;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.groups.ConvertGroup;
import lombok.*;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UnitDto {
    private int UNID;

    private UserDto user;

    @Valid
    @ConvertGroup(to = LanguageValidationGroup.class)
    @NotNull(message = "Language should not be null")
    private LanguageDto language;

    @Valid
    @ConvertGroup(to = LanguageValidationGroup.class)
    @NotNull(message = "Language2 should not be null")
    private LanguageDto language2;

    @NotBlank(message = "Unit-Name(name) should not be null")
    private String name;

    private String label;

    private String description;

    @NotNull(message = "Exception should not be null")
    @Valid
    private UnitExceptionDto exception;

    private UnitStatsDto stats;

    private Set<KeywordDto> keywords;
}
