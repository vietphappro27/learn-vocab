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
@Table(name = "vocabulary_examples")
@Getter
@Setter
@NoArgsConstructor
public class VocabularyExample {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "meaning_id", nullable = false)
    private VocabularyMeaning meaning;

    @Column(name = "sentence_en", nullable = false, columnDefinition = "text")
    private String sentenceEn;

    @Column(name = "sentence_vi", columnDefinition = "text")
    private String sentenceVi;

    @Column(name = "audio_url", columnDefinition = "text")
    private String audioUrl;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder = 0;
}
