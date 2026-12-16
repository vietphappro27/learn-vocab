package com.vietphap.backend.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "vocabulary_meanings")
@Getter
@Setter
@NoArgsConstructor
public class VocabularyMeaning {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vocabulary_id", nullable = false)
    private Vocabulary vocabulary;

    @Column(name = "part_of_speech", length = 30)
    private String partOfSpeech;

    @Column(name = "meaning_vi", nullable = false, columnDefinition = "text")
    private String meaningVi;

    @Column(name = "definition_en", columnDefinition = "text")
    private String definitionEn;

    @Column(name = "cefr_level", length = 5)
    private String cefrLevel;

    @Column(name = "image_url", columnDefinition = "text")
    private String imageUrl;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder = 0;
}
