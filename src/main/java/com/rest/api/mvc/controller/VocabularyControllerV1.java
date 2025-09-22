package com.rest.api.mvc.controller;

import com.rest.api.config.mapper.Mapper;
import com.rest.api.mvc.model.dto.common.DictionaryDto;
import com.rest.api.mvc.model.entity.unit.UnitCollectionEntity;
import com.rest.api.mvc.service.vocabulary.VocabularyService;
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
 * Controller class handling CRUD operations for vocabularies within a specific unit.
 */
@RestController
@RequestMapping("/v1/units/{UNID}/vocabulary")
public class VocabularyControllerV1 {
    private static final Logger LOGGER = LoggerFactory.getLogger(VocabularyControllerV1.class);
    private final VocabularyService service;
    private final Mapper<UnitCollectionEntity, DictionaryDto> vocabularyMapper;

    /**
     * Constructor to initialize the controller with VocabularyService and Mapper dependencies.
     *
     * @param service          The VocabularyService to handle vocabulary operations.
     * @param vocabularyMapper The Mapper for converting UnitCollectionEntity to DictionaryDto and vice versa.
     */
    @Autowired
    public VocabularyControllerV1(VocabularyService service, Mapper<UnitCollectionEntity, DictionaryDto> vocabularyMapper) {
        this.service = service;
        this.vocabularyMapper = vocabularyMapper;
    }

    /**
     * Endpoint to get all vocabularies within a specific unit with pagination.
     *
     * @param UNID       The unique identifier of the unit.
     * @param pageNumber The page number for pagination.
     * @param pageSize   The page size for pagination.
     * @return ResponseEntity with a list of DictionaryDto and HTTP status 200 OK.
     */
    @RequestMapping(value = "", method = RequestMethod.GET)
    public ResponseEntity<List<DictionaryDto>> getVocabularies(@PathVariable int UNID, @RequestParam int pageNumber, @RequestParam int pageSize) {
        LOGGER.debug("Received request to list all vocabularies from unit UNID: {}", UNID);

        List<UnitCollectionEntity> unitCollectionEntities = service.getVocabularies(UNID, pageNumber, pageSize);

        return new ResponseEntity<>(vocabularyMapper.mapListTo(unitCollectionEntities), HttpStatus.OK);
    }

    /**
     * Endpoint to add a new vocabulary to a specific unit.
     *
     * @param UNID          The unique identifier of the unit.
     * @param dictionaryDto The DictionaryDto object containing vocabulary details.
     * @return ResponseEntity with DictionaryDto of the created vocabulary and HTTP status 201 Created.
     */
    @PreAuthorize("hasAuthority('admin') or authentication.principal.isOwner(#UNID)")
    @RequestMapping(value = "", method = RequestMethod.POST)
    public ResponseEntity<DictionaryDto> postVocabulary(@PathVariable int UNID, @Valid @RequestBody DictionaryDto dictionaryDto) {
        LOGGER.debug("Received request to add a new vocabulary {} in unit UNID {}", dictionaryDto, UNID);

        UnitCollectionEntity unitCollectionEntity = vocabularyMapper.mapFrom(dictionaryDto);
        UnitCollectionEntity updatedUnitCollectionEntity = service.postVocabulary(UNID, unitCollectionEntity);

        return new ResponseEntity<>(vocabularyMapper.mapTo(updatedUnitCollectionEntity), HttpStatus.CREATED);
    }

    /**
     * Endpoint to delete a vocabulary from a specific unit.
     *
     * @param UNID The unique identifier of the unit.
     * @param WID  The unique identifier of the vocabulary to be deleted.
     * @return ResponseEntity with HTTP status 204 No Content indicating successful deletion.
     */
    @PreAuthorize("hasAuthority('admin') or authentication.principal.isOwner(#UNID)")
    @RequestMapping(value = "/{WID}", method = RequestMethod.DELETE)
    public ResponseEntity<HttpStatus> deleteVocabulary(@PathVariable int UNID, @PathVariable int WID) {
        LOGGER.debug("Received request to delete the vocabulary in unit UNID {} with id {}", UNID, WID);

        service.deleteVocabulary(UNID, WID);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
