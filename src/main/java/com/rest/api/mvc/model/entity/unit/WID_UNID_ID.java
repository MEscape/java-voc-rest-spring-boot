package com.rest.api.mvc.model.entity.unit;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class WID_UNID_ID implements Serializable {
    private int UNID;
    private int WID;
}
