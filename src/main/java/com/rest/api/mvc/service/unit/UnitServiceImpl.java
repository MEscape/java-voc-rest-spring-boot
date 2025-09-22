package com.rest.api.mvc.service.unit;

import com.rest.api.exception.custom.UnitException;
import com.rest.api.mvc.model.dto.unit.UnitDto;
import com.rest.api.mvc.model.entity.unit.UnitEntity;
import com.rest.api.mvc.model.entity.user.UserEntity;
import com.rest.api.mvc.repository.UnitRepository;
import com.rest.api.security.SecurityConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

/**
 * Implementation of the UnitService interface that provides methods to perform CRUD operations on UnitEntity objects.
 */
@Service
public class UnitServiceImpl implements UnitService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UnitServiceImpl.class);
    private final UnitRepository unitRepository;

    @Autowired
    public UnitServiceImpl(final UnitRepository repository) {
        this.unitRepository = repository;
    }

    /**
     * Retrieves a list of all units with pagination.
     *
     * @param pageNumber The page number for pagination.
     * @param pageSize   The page size for pagination.
     * @return List of UnitEntity objects.
     */
    @Override
    @Transactional(readOnly = true)
    public List<UnitEntity> getUnits(final int pageNumber, final int pageSize) {
        LOGGER.debug("Retrieving the list of all units from page {} of {}", pageNumber, pageSize);
        Pageable pages = PageRequest.of(pageNumber, pageSize);

        if (SecurityConstants.isAdmin()) {
            return unitRepository.findAllByOrderByStatsScoreDesc(pages);
        } else {
            return unitRepository.findByExceptionVisibleOrderByStatsScoreDesc("all", pages);
        }
    }

    /**
     * Retrieves a list of units by a keyword with pagination.
     *
     * @param keyword The keyword to search for in unit names.
     * @return List of UnitEntity objects.
     */
    @Override
    @Transactional(readOnly = true)
    public List<UnitEntity> getUnitsByKeyword(final String keyword) {
        LOGGER.debug("Retrieving the list of all units by keyword {}", keyword);
        Pageable pages = PageRequest.of(0, 20);

        if (SecurityConstants.isAdmin()) {
            return unitRepository.findByNameContaining(keyword, pages);
        } else {
            return unitRepository.findByExceptionVisibleAndNameContaining("all", keyword, pages);
        }
    }

    /**
     * Retrieves a specific unit by UNID.
     *
     * @param UNID The unique identifier of the unit to retrieve.
     * @return The UnitEntity object.
     * @throws UnitException if the unit is not found or not visible to the current user.
     */
    @Override
    @Transactional(readOnly = true)
    public UnitEntity getUnit(final int UNID) {
        LOGGER.debug("Retrieving the unit with UNID {}", UNID);
        UnitEntity unitEntity = unitRepository.findById(UNID).orElse(null);

        if (unitEntity == null)
            throw new UnitException("Unit with UNID " + UNID + " not found", HttpStatus.BAD_REQUEST);

        if (!Objects.equals(unitEntity.getException().getVisible(), "all")
                && !(SecurityConstants.isCurrentUser(unitEntity.getUser().getUID()) || SecurityConstants.isAdmin()))
            throw new UnitException("Unit with UNID " + UNID + " is not visible", HttpStatus.FORBIDDEN);

        return unitEntity;
    }

    /**
     * Creates a new unit.
     *
     * @param unitEntity The UnitEntity object representing the unit to be created.
     * @return The created UnitEntity object.
     */
    @Override
    @Transactional
    public UnitEntity postUnit(UnitEntity unitEntity) {
        LOGGER.debug("Creating unit: {}", unitEntity);

        UserEntity user = new UserEntity();
        user.setUID(SecurityConstants.getUID());
        unitEntity.setUser(user, true);
        unitEntity.getException().setUnit(unitEntity);
        unitEntity.getStats().setUnit(unitEntity);

        return unitRepository.save(unitEntity);
    }

    /**
     * Updates an existing unit.
     *
     * @param unitEntity The UnitEntity object representing the updated unit information.
     * @param UNID       The unique identifier of the unit to update.
     * @return The updated UnitEntity object.
     * @throws UnitException if the unit to update is not found.
     */
    @Override
    @Transactional
    public UnitEntity updateUnit(final UnitEntity unitEntity, final UnitDto unitDto, final int UNID) {
        LOGGER.debug("Updating unit: {}", unitEntity);
        unitEntity.setUNID(UNID);

        UnitEntity existingUnitEntity = unitRepository.findById(UNID).orElse(null);

        if (existingUnitEntity == null)
            throw new UnitException("Unit with UNID " + UNID + " not found", HttpStatus.BAD_REQUEST);

        setNewValuesUnit(unitEntity, unitDto);

        return unitRepository.save(unitEntity);
    }

    /**
     * Deletes a unit by UNID.
     *
     * @param UNID The unique identifier of the unit to delete.
     * @throws UnitException if the unit to delete is not found.
     */
    @Override
    @Transactional
    public void deleteUnit(final int UNID) {
        LOGGER.debug("Deleting unit with UNID {}", UNID);
        UnitEntity unitEntity = unitRepository.findById(UNID).orElse(null);

        if (unitEntity == null)
            throw new UnitException("Unit with UNID " + UNID + " not found", HttpStatus.BAD_REQUEST);

        unitRepository.delete(unitEntity);
    }

    /**
     * Sets field relations for the unit entity before saving.
     *
     * @param unitEntity The UnitEntity object to set relations for.
     */
    private void setNewValuesUnit(final UnitEntity unitEntity, final UnitDto unitDto) {
        unitEntity.setName(unitDto.getName());
        unitEntity.getLanguage().setLID(unitDto.getLanguage().getLID());
        unitEntity.getLanguage2().setLID(unitDto.getLanguage2().getLID());
        unitEntity.getException().setDifficulty(unitDto.getException().getDifficulty());

        if (unitDto.getDescription() != null)
            unitEntity.setDescription(unitDto.getDescription());

        if (unitDto.getLabel() != null)
            unitEntity.setLabel(unitDto.getLabel());

        if (unitDto.getException().getVisible() != null)
            unitEntity.getException().setVisible(unitDto.getException().getVisible());

        if (unitDto.getException().getEditable() != null)
            unitEntity.getException().setEditable(unitDto.getException().getEditable());

        if (unitDto.getStats() != null)
            throw new UnitException("Unit-Stats cannot be changed manually after the unit was created", HttpStatus.FORBIDDEN);
    }
}
