package com.rest.api.mvc.model.entity.common;

import com.rest.api.mvc.model.entity.unit.UnitEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "keyword", uniqueConstraints = @UniqueConstraint(columnNames = "keyword"))
public class KeywordEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int KID;

    private String keyword;

    @ManyToMany(mappedBy = "keywords", fetch = FetchType.LAZY)
    private Set<UnitEntity> units;
}