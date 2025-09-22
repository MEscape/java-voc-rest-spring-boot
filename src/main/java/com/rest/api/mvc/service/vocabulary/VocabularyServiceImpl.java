package com.rest.api.mvc.service.vocabulary;

import com.rest.api.exception.custom.VocabularyException;
import com.rest.api.mvc.model.entity.common.DictionaryEntity;
import com.rest.api.mvc.model.entity.unit.UnitCollectionEntity;
import com.rest.api.mvc.model.entity.unit.WID_UNID_ID;
import com.rest.api.mvc.repository.DictionaryRepository;
import com.rest.api.mvc.repository.UnitCollectionRepository;
import com.rest.api.mvc.service.unit.UnitServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementation of the VocabularyService interface that provides methods to manage UnitCollectionEntity objects (vocabularies).
 */
@Service
public class VocabularyServiceImpl implements VocabularyService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UnitServiceImpl.class);
    private final UnitCollectionRepository unitCollectionRepository;
    private final DictionaryRepository dictionaryRepository;

    @Autowired
    public VocabularyServiceImpl(final UnitCollectionRepository unitCollectionRepository, DictionaryRepository dictionaryRepository) {
        this.unitCollectionRepository = unitCollectionRepository;
        this.dictionaryRepository = dictionaryRepository;
    }

    /**
     * Retrieves a paginated list of all vocabularies within a unit.
     *
     * @param UNID      The unique identifier of the unit.
     * @param pageNumber The page number for pagination.
     * @param pageSize   The page size for pagination.
     * @return List of UnitCollectionEntity objects representing vocabularies.
     */
    @Override
    @Transactional(readOnly = true)
    public List<UnitCollectionEntity> getVocabularies(int UNID, int pageNumber, int pageSize) {
        LOGGER.debug("Retrieving the list of all vocabularies from page {} of {}", pageNumber, pageSize);
        Pageable pages = PageRequest.of(pageNumber, pageSize);

        return unitCollectionRepository.findById_UNID(UNID, pages);
    }

    /**
     * Creates a new vocabulary (UnitCollectionEntity) within a unit (UNID).
     *
     * @param UNID               The unique identifier of the unit.
     * @param unitCollectionEntity The UnitCollectionEntity object representing the vocabulary to create.
     * @return The created UnitCollectionEntity object.
     */
    @Override
    @Transactional
    public UnitCollectionEntity postVocabulary(int UNID, UnitCollectionEntity unitCollectionEntity) {
        LOGGER.debug("Creating {} inside UNID {}", unitCollectionEntity, UNID);
        DictionaryEntity savedDictionary = dictionaryRepository.save(unitCollectionEntity.getDictionary());

        unitCollectionEntity.setId(new WID_UNID_ID(UNID, savedDictionary.getWordID()));
        return unitCollectionRepository.save(unitCollectionEntity);
    }

    /**
     * Deletes a specific vocabulary (UnitCollectionEntity) within a unit (UNID) by its Word ID (WID).
     *
     * @param UNID The unique identifier of the unit.
     * @param WID  The unique Word ID of the vocabulary to delete.
     * @throws VocabularyException if the vocabulary is not found within the unit.
     */
    @Override
    @Transactional
    public void deleteVocabulary(int UNID, int WID) {
        LOGGER.debug("Deleting the vocabulary WID {} from UNID {}", WID, UNID);
        List<UnitCollectionEntity> unitCollectionEntities = unitCollectionRepository.findAllById_WID(WID);
        if (unitCollectionEntities == null || unitCollectionEntities.isEmpty()) {
            throw new VocabularyException("Vocabulary with WID " + WID + " in Unit UNID " + UNID + " not found", HttpStatus.BAD_REQUEST);
        }

        if (unitCollectionEntities.size() > 1) {
            UnitCollectionEntity unitCollectionEntity = unitCollectionRepository.findById_UNIDAndId_WID(UNID, WID);
            if (unitCollectionEntity == null) {
                throw new VocabularyException("Vocabulary with WID " + WID + " in Unit UNID " + UNID + " not found", HttpStatus.BAD_REQUEST);
            }

            unitCollectionRepository.delete(unitCollectionEntity);
        } else {
            dictionaryRepository.delete(unitCollectionEntities.getFirst().getDictionary());
        }
    }
}
