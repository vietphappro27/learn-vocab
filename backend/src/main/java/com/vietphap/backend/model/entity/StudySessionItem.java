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
import java.time.Instant;
import java.util.Map;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(
        name = "study_session_items",
        uniqueConstraints = @UniqueConstraint(columnNames = {"session_id", "sort_order"})
)
@Getter
@Setter
@NoArgsConstructor
public class StudySessionItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "session_id", nullable = false)
    private StudySession session;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "meaning_id", nullable = false)
    private VocabularyMeaning meaning;

    @Column(name = "question_type", nullable = false, length = 30)
    private String questionType;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "question_payload", nullable = false, columnDefinition = "jsonb")
    private Map<String, Object> questionPayload;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "expected_answer", columnDefinition = "jsonb")
    private Map<String, Object> expectedAnswer;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "user_answer", columnDefinition = "jsonb")
    private Map<String, Object> userAnswer;

    @Column(name = "is_correct")
    private Boolean isCorrect;

    @Column(name = "response_time_ms")
    private Integer responseTimeMs;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder = 0;

    @Column(name = "answered_at")
    private Instant answeredAt;
}
