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
@Table(name = "vocabulary_pronunciations")
@Getter
@Setter
@NoArgsConstructor
public class VocabularyPronunciation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vocabulary_id", nullable = false)
    private Vocabulary vocabulary;

    // Composite FK (meaning_id, vocabulary_id) -> vocabulary_meanings(id, vocabulary_id) is enforced at the database level
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "meaning_id")
    private VocabularyMeaning meaning;

    @Column(nullable = false, length = 10)
    private String accent;

    @Column(length = 255)
    private String phonetic;

    @Column(name = "audio_url", columnDefinition = "text")
    private String audioUrl;
}
