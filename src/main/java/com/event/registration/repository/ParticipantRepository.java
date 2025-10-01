package com.event.registration.repository;

import com.event.registration.model.Participant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Participant entity
 */
@Repository
public interface ParticipantRepository extends JpaRepository<Participant, Long> {
    
    /**
     * Check if participant with given email exists
     */
    boolean existsByEmail(String email);
    
    /**
     * Find participant by email
     */
    Optional<Participant> findByEmail(String email);
}

