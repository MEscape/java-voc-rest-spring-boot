package com.rest.api.mvc.model.entity.unit;

import com.rest.api.mvc.model.entity.common.DictionaryEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "unitCollection")
public class UnitCollectionEntity {
    @EmbeddedId
    private WID_UNID_ID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "WID", insertable = false, updatable = false)
    private DictionaryEntity dictionary;
}
