package com.rest.api.mvc.model.entity.unit;

import com.rest.api.exception.custom.UnitException;
import com.rest.api.security.SecurityConstants;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.http.HttpStatus;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "unitData")
public class UnitStatsEntity {
    @Id
    private int UNID;

    private int clicked = 1;
    public void setClicked(int clicked) {
        if (!SecurityConstants.isAdmin() && clicked != 1)
            throw new UnitException("Only admin can modify the stats of a unit.", HttpStatus.FORBIDDEN);

        if (clicked >= 0)
            this.clicked = clicked;
    }

    private int favourite = 0;
    public void setFavourite(int favourite) {
        if (!SecurityConstants.isAdmin() && favourite != 0)
            throw new UnitException("Only admin can modify the stats of a unit.", HttpStatus.FORBIDDEN);

        if (favourite >= 0)
            this.favourite = favourite;
    }

    @Column(name = "`like`")
    private int like = 0;
    public void setLike(int like) {
        if (!SecurityConstants.isAdmin() && like != 0)
            throw new UnitException("Only admin can modify the stats of a unit.", HttpStatus.FORBIDDEN);

        if (like >= 0)
            this.like = like;
    }

    private int dislike = 0;
    public void setDislike(int dislike) {
        if (!SecurityConstants.isAdmin() && dislike != 0)
            throw new UnitException("Only admin can modify the stats of a unit.", HttpStatus.FORBIDDEN);

        if (dislike >= 0)
            this.dislike = dislike;
    }

    private float score = 0.0F;
    public void setScore(float score) {
        if (!SecurityConstants.isAdmin() && score != 0.0)
            throw new UnitException("Only admin can modify the stats of a unit.", HttpStatus.FORBIDDEN);

        if (score >= 0.0)
            this.score = score;
    }

    @Setter(AccessLevel.NONE)
    private long playtime;

    @MapsId
    @OneToOne
    @JoinColumn(name = "UNID")
    private UnitEntity unit;
}
