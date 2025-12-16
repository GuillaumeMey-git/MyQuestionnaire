package com.gmeyer.MyQuestionnaire.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "questionnaires")
public class Questionnaire extends AbstractEntity {

    private String title;
    private Integer nbLike;

    @ManyToOne
    @JoinColumn(name = "iduser")
    private User user;

    @ManyToOne
    @JoinColumn(name = "idcategorie")
    private Category category;

    @OneToMany(mappedBy = "questionnaire")
    private List<Question> questions;
}

