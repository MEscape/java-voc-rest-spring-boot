package com.rest.api.mvc.model.entity.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.rest.api.security.SecurityConstants;
import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "userInfo")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int UID;

    private String username;

    private String email;

    public String getEmail(boolean exception) {
        return this.email;
    }


    public String getEmail() {
        if(SecurityConstants.isAdmin() || SecurityConstants.isCurrentUser(this.getUID()))
            return this.email;

        return null;
    }

    private String password;

    public String getPassword(boolean exception) {
        return this.password;
    }

    public String getPassword() {
        if(SecurityConstants.isAdmin() || SecurityConstants.isCurrentUser(this.getUID()))
            return this.password;

        return null;
    }

    private String img;

    private boolean verified = true;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    @PrimaryKeyJoinColumn
    @JsonIgnore
    private MetaEntity meta;
}
