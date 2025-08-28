package com.sdeprep.knowledgebase.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Note {

    @Id
    @GeneratedValue
    private Long id;
    private String title;
    private String content;

    @Enumerated(EnumType.STRING)
    private NoteType type;
    private LocalDateTime createdAt;
}
