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
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;
import java.time.Instant;

import com.vietphap.backend.model.entity.base.BaseEntity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "user_vocabularies",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "meaning_id"})
)
@Getter
@Setter
@NoArgsConstructor
public class UserVocabulary extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "meaning_id", nullable = false)
    private VocabularyMeaning meaning;

    @Column(name = "learning_status", nullable = false, length = 20)
    private String learningStatus = "NEW";

    @Column(name = "memory_level")
    private Short memoryLevel;

    @Column(name = "review_enabled", nullable = false)
    private Boolean reviewEnabled = true;

    @Column(name = "source_type", nullable = false, length = 20)
    private String sourceType = "COURSE";

    @Column(name = "repetition_count", nullable = false)
    private Integer repetitionCount = 0;

    @Column(name = "correct_count", nullable = false)
    private Integer correctCount = 0;

    @Column(name = "incorrect_count", nullable = false)
    private Integer incorrectCount = 0;

    @Column(name = "interval_days", nullable = false)
    private Integer intervalDays = 0;

    @Column(name = "ease_factor", nullable = false)
    private Double easeFactor = 2.5;

    @Column(name = "next_review_at")
    private Instant nextReviewAt;

    @Column(name = "last_reviewed_at")
    private Instant lastReviewedAt;

    @Column(name = "first_learned_at")
    private Instant firstLearnedAt;

    @Version
    @Column(nullable = false)
    private Long version = 0L;
}
