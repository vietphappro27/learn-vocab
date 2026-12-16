package com.vietphap.backend.model.entity;

import com.vietphap.backend.model.entity.base.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "vocabularies")
@Getter
@Setter
@NoArgsConstructor
public class Vocabulary extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String word;

    @Column(name = "normalized_word", nullable = false, unique = true, length = 255)
    private String normalizedWord;

    @Column(name = "word_type", nullable = false, length = 30)
    private String wordType = "WORD";

    @Column(length = 100)
    private String source;

    @Column(nullable = false, length = 20)
    private String status = "DRAFT";
}
