package com.rest.api.mvc.model.entity.user;

import com.rest.api.exception.custom.UserException;
import com.rest.api.security.SecurityConstants;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.http.HttpStatus;

import java.util.Date;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "meta")
public class MetaEntity {
    @Id
    private int UID;

    private int LID;

    @CreatedDate
    @Setter(AccessLevel.NONE)
    private Date created = new Date();

    private String visible;

    private String role = "normal";

    public void setRole(String role) {
        if (!SecurityConstants.isAdmin() && role != null)
            throw new UserException("Only admin can modify the role.", HttpStatus.FORBIDDEN);

        if(role != null)
            this.role = role;
    }

    @MapsId
    @OneToOne
    @JoinColumn(name = "UID")
    private UserEntity user;
}