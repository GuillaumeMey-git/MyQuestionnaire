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
@Table(name = "responses")
public class Response extends AbstractEntity {

    private String text;
    private Boolean isRight;

    @ManyToOne
    @JoinColumn(name = "idquestion")
    private Question question;
}

