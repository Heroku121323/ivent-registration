package com.event.registration.service;

import com.event.registration.model.Participant;
import com.event.registration.repository.ParticipantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service class for managing participants
 */
@Service
@RequiredArgsConstructor
public class ParticipantService {

    private final ParticipantRepository participantRepository;

    /**
     * Get all participants
     */
    public List<Participant> getAllParticipants() {
        return participantRepository.findAll();
    }

    /**
     * Get participant by ID
     */
    public Optional<Participant> getParticipantById(Long id) {
        return participantRepository.findById(id);
    }

    /**
     * Register a new participant
     * @throws IllegalArgumentException if email already exists
     */
    @Transactional
    public Participant registerParticipant(Participant participant) {
        if (participantRepository.existsByEmail(participant.getEmail())) {
            throw new IllegalArgumentException("Участник с таким email уже зарегистрирован");
        }
        return participantRepository.save(participant);
    }

    /**
     * Update participant
     * @throws IllegalArgumentException if email is taken by another participant
     */
    @Transactional
    public Participant updateParticipant(Long id, Participant updatedParticipant) {
        Participant existingParticipant = participantRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Участник не найден"));

        // Check if email is being changed and if new email is already taken
        if (!existingParticipant.getEmail().equals(updatedParticipant.getEmail())) {
            if (participantRepository.existsByEmail(updatedParticipant.getEmail())) {
                throw new IllegalArgumentException("Участник с таким email уже зарегистрирован");
            }
        }

        existingParticipant.setName(updatedParticipant.getName());
        existingParticipant.setEmail(updatedParticipant.getEmail());

        return participantRepository.save(existingParticipant);
    }

    /**
     * Delete participant by ID
     */
    @Transactional
    public void deleteParticipant(Long id) {
        if (!participantRepository.existsById(id)) {
            throw new IllegalArgumentException("Участник не найден");
        }
        participantRepository.deleteById(id);
    }

    /**
     * Check if email is available
     */
    public boolean isEmailAvailable(String email) {
        return !participantRepository.existsByEmail(email);
    }
}

