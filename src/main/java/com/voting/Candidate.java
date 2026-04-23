package com.voting;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int voteCount = 0;
    public Candidate() {}

    public Candidate(String name) {
        this.name = name;
    }
}