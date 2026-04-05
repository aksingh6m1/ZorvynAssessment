package com.example.zorvyn.ENTITY;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

import com.example.zorvyn.ENUMS.RecordType;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class FinancialRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;

    @Enumerated(EnumType.STRING)
    private RecordType type;

    private String category;

    private LocalDate date;

    private String description;

    @ManyToOne
    private User createdBy;
}

