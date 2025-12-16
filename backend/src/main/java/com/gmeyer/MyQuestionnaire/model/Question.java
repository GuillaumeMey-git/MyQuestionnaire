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
@Table(name = "questions")
public class Question extends AbstractEntity {

    private String text;

    @ManyToOne
    @JoinColumn(name = "idquestionnaire")
    private Questionnaire questionnaire;

    @OneToMany(mappedBy = "question")
    private List<Response> responses;
}

