package com.rest.api.mvc.controller;

import com.rest.api.config.mapper.Mapper;
import com.rest.api.exception.CustomExceptionHandler;
import com.rest.api.exception.custom.UnitException;
import com.rest.api.mvc.model.dto.unit.UnitDto;
import com.rest.api.mvc.model.entity.unit.UnitEntity;
import com.rest.api.mvc.model.entity.user.UserEntity;
import com.rest.api.mvc.service.unit.UnitService;
import com.rest.api.security.userDetails.CustomUserDetails;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller class handling CRUD operations for units.
 */
@RestController
@RequestMapping("/v1/units")
public class UnitControllerV1 {
    private static final Logger LOGGER = LoggerFactory.getLogger(UnitControllerV1.class);
    private final UnitService service;
    private final Mapper<UnitEntity, UnitDto> unitMapper;

    /**
     * Constructor to initialize the controller with UnitService and Mapper dependencies.
     *
     * @param service   The UnitService to handle unit operations.
     * @param unitMapper The Mapper for converting UnitEntity to UnitDto and vice versa.
     */
    @Autowired
    public UnitControllerV1(final UnitService service, Mapper<UnitEntity, UnitDto> unitMapper) {
        this.service = service;
        this.unitMapper = unitMapper;
    }

    /**
     * Endpoint to get all units with pagination.
     *
     * @param pageNumber The page number for pagination.
     * @param pageSize   The page size for pagination.
     * @return ResponseEntity with a list of UnitDto and HTTP status 200 OK.
     */
    @RequestMapping(value = "", method = RequestMethod.GET)
    public ResponseEntity<List<UnitDto>> getUnits(@RequestParam int pageNumber, @RequestParam int pageSize) {
        LOGGER.debug("Received request to list all units");

        List<UnitEntity> unitEntity = service.getUnits(pageNumber, pageSize);

        return new ResponseEntity<>(unitMapper.mapListTo(unitEntity), HttpStatus.OK);
    }

    /**
     * Endpoint to get all units that contain a specific keyword in their name.
     *
     * @param keyword The keyword to search for in unit names.
     * @return ResponseEntity with a list of UnitDto and HTTP status 200 OK.
     */
    @RequestMapping(value = "/name/{keyword}", method = RequestMethod.GET)
    public ResponseEntity<List<UnitDto>> getUnitsByKeyword(@PathVariable String keyword) {
        LOGGER.debug("Received request to list all units with keyword {}", keyword);

        List<UnitEntity> unitEntity = service.getUnitsByKeyword(keyword);

        return new ResponseEntity<>(unitMapper.mapListTo(unitEntity), HttpStatus.OK);
    }

    /**
     * Endpoint to get a specific unit by its unique identifier (UNID).
     *
     * @param UNID The unique identifier of the unit.
     * @return ResponseEntity with UnitDto of the requested unit and HTTP status 200 OK.
     */
    @RequestMapping(value = "/{UNID}", method = RequestMethod.GET)
    public ResponseEntity<UnitDto> getUnit(@PathVariable int UNID) {
        LOGGER.debug("Received request to get unit by id {}", UNID);

        UnitEntity unitEntity = service.getUnit(UNID);

        return new ResponseEntity<>(unitMapper.mapTo(unitEntity), HttpStatus.OK);
    }

    /**
     * Endpoint to create a new unit.
     *
     * @param unitDto The UnitDto object containing unit details to be created.
     * @return ResponseEntity with UnitDto of the created unit and HTTP status 201 Created.
     */
    @RequestMapping(value = "", method = RequestMethod.POST)
    public ResponseEntity<UnitDto> postUnit(@Valid @RequestBody UnitDto unitDto) {
        LOGGER.debug("Received request to add a new unit {}", unitDto);

        UnitEntity unitEntity = unitMapper.mapFrom(unitDto);
        UnitEntity createdUnitEntity = service.postUnit(unitEntity);

        return new ResponseEntity<>(unitMapper.mapTo(createdUnitEntity), HttpStatus.CREATED);
    }

    //TODO: IGNORE DUPLICATE
    /**
     * Endpoint to update an existing unit by its unique identifier (UNID).
     *
     * @param UNID    The unique identifier of the unit to be updated.
     * @param unitDto The UnitDto object containing updated unit details.
     * @return ResponseEntity with UnitDto of the updated unit and HTTP status 200 OK.
     */
    @PreAuthorize("hasAuthority('admin') or authentication.principal.isOwner(#UNID)")
    @RequestMapping(value = "/{UNID}", method = RequestMethod.PUT)
    public ResponseEntity<UnitDto> updateUnit(@PathVariable int UNID, @Valid @RequestBody UnitDto unitDto) {
        LOGGER.debug("Received request to update the unit {} with id {}", unitDto, UNID);

        UnitEntity unitEntity = CustomUserDetails.getUnit();
        UnitEntity updatedUnit = service.updateUnit(unitEntity, unitDto, UNID);

        return new ResponseEntity<>(unitMapper.mapTo(updatedUnit), HttpStatus.OK);
    }

    /**
     * Endpoint to delete an existing unit by its unique identifier (UNID).
     *
     * @param UNID The unique identifier of the unit to be deleted.
     * @return ResponseEntity with HTTP status 204 No Content indicating successful deletion.
     */
    @PreAuthorize("hasAuthority('admin') or authentication.principal.isOwner(#UNID)")
    @RequestMapping(value = "/{UNID}", method = RequestMethod.DELETE)
    public ResponseEntity<HttpStatus> deleteUnit(@PathVariable int UNID) {
        LOGGER.debug("Received request to delete the unit with id {}", UNID);

        service.deleteUnit(UNID);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    /**
     * Exception handler method to handle UnitException and return a customized error response.
     *
     * @param e The UnitException that occurred.
     * @return ResponseEntity with customized error response and HTTP status 409 Conflict.
     */
    @ExceptionHandler
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<Object> handleUnitException(UnitException e) {
        return CustomExceptionHandler.handleException(
                e.getMessage(), e.getHttpStatus()
        );
    }
}
