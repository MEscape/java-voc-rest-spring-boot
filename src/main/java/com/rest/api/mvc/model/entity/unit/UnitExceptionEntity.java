package com.rest.api.mvc.model.entity.unit;

import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "unitException")
public class UnitExceptionEntity {
    @Id
    private int UNID;

    private String editable = "none";

    private String visible = "all";

    private String difficulty;

    @MapsId
    @OneToOne
    @JoinColumn(name = "UNID")
    private UnitEntity unit;
}
