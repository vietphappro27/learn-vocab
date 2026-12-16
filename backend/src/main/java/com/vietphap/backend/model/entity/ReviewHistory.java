package com.vietphap.backend.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.Instant;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "review_histories")
@Getter
@Setter
@NoArgsConstructor
public class ReviewHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_vocabulary_id", nullable = false)
    private UserVocabulary userVocabulary;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_item_id", unique = true)
    private StudySessionItem sessionItem;

    @Column(nullable = false)
    private Short rating;

    @Column(name = "previous_level")
    private Short previousLevel;

    @Column(name = "new_level", nullable = false)
    private Short newLevel;

    @Column(name = "previous_interval_days", nullable = false)
    private Integer previousIntervalDays;

    @Column(name = "new_interval_days", nullable = false)
    private Integer newIntervalDays;

    @Column(name = "previous_ease_factor", nullable = false)
    private Double previousEaseFactor;

    @Column(name = "new_ease_factor", nullable = false)
    private Double newEaseFactor;

    @Column(name = "previous_due_at")
    private Instant previousDueAt;

    @Column(name = "next_review_at", nullable = false)
    private Instant nextReviewAt;

    @Column(name = "algorithm_version", nullable = false, length = 30)
    private String algorithmVersion = "SM2_V1";

    @CreationTimestamp
    @Column(name = "reviewed_at", nullable = false, updatable = false)
    private Instant reviewedAt;
}
