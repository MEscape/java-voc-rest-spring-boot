package com.rest.api.mvc.model.entity.unit;

import com.rest.api.mvc.model.entity.common.KeywordEntity;
import com.rest.api.mvc.model.entity.common.LanguageEntity;
import com.rest.api.mvc.model.entity.user.UserEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Setter
@Getter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "unit")
public class UnitEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int UNID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UID")
    private UserEntity user;
    public UserEntity getUser() {
        UserEntity user = new UserEntity();
        user.setUID(this.user.getUID());
        user.setUsername(this.user.getUsername());

        return user;
    }
    public void setUser(UserEntity user, boolean exception) {
        if (exception) {
            this.user = user;
        }
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LID")
    private LanguageEntity language;
    public LanguageEntity getLanguage() {
        LanguageEntity language = new LanguageEntity();
        language.setLID(this.language.getLID());

        return language;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nativeLanguage")
    private LanguageEntity language2;
    public LanguageEntity getLanguage2() {
        LanguageEntity language2 = new LanguageEntity();
        language2.setLID(this.language2.getLID());

        return language2;
    }

    private String name;

    private String label;

    private String description;

    @OneToOne(mappedBy = "unit", cascade = CascadeType.ALL)
    @PrimaryKeyJoinColumn
    private UnitExceptionEntity exception;

    @OneToOne(mappedBy = "unit", cascade = CascadeType.ALL)
    @PrimaryKeyJoinColumn
    private UnitStatsEntity stats;

    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinTable(name = "unitKeyword",
        joinColumns = @JoinColumn(name = "UNID"),
        inverseJoinColumns = @JoinColumn(name = "KID")
    )
    private Set<KeywordEntity> keywords;
}
