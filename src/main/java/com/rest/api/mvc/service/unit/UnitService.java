package com.rest.api.mvc.service.unit;

import com.rest.api.mvc.model.dto.unit.UnitDto;
import com.rest.api.mvc.model.entity.unit.UnitEntity;

import java.util.List;

public interface UnitService {
    //GET
    List<UnitEntity> getUnits(final int pageNumber, final int pageSize);
    List<UnitEntity> getUnitsByKeyword(final String keyword);
    UnitEntity getUnit(final int UNID);

    //POST
    UnitEntity postUnit(final UnitEntity unitEntity);

    //PUT
    UnitEntity updateUnit(final UnitEntity unitEntity, final UnitDto unitDto, final int UNID);

    //DELETE
    void deleteUnit(final int UNID);
}
