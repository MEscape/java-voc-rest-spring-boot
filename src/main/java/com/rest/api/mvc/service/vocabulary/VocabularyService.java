package com.rest.api.mvc.service.vocabulary;

import com.rest.api.mvc.model.entity.unit.UnitCollectionEntity;

import java.util.List;

public interface VocabularyService {
    //GET
    List<UnitCollectionEntity> getVocabularies(final int UNID, final int pageNumber, final int pageSize);

    //POST
    UnitCollectionEntity postVocabulary(final int UNID, final UnitCollectionEntity unitCollectionEntity);

    //DELETE
    void deleteVocabulary(final int UNID, final int WID);
}
