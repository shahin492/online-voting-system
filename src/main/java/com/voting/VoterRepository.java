package com.voting;
import org.springframework.data.jpa.repository.JpaRepository;
public interface VoterRepository extends JpaRepository<Voter, Long> {
    Voter findByVoterId(String voterId);
}