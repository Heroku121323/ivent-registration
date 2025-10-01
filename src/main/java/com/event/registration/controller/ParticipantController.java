package com.event.registration.controller;

import com.event.registration.model.Participant;
import com.event.registration.service.ParticipantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controller for handling participant-related requests
 */
@Controller
@RequiredArgsConstructor
public class ParticipantController {

    private final ParticipantService participantService;

    /**
     * Home page
     */
    @GetMapping("/")
    public String home() {
        return "index";
    }

    /**
     * Display list of all participants
     */
    @GetMapping("/participants")
    public String listParticipants(Model model) {
        model.addAttribute("participants", participantService.getAllParticipants());
        return "participants";
    }

    /**
     * Show registration form
     */
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("participant", new Participant());
        return "register";
    }

    /**
     * Process registration form
     */
    @PostMapping("/register")
    public String registerParticipant(@Valid @ModelAttribute("participant") Participant participant,
                                     BindingResult bindingResult,
                                     RedirectAttributes redirectAttributes,
                                     Model model) {
        if (bindingResult.hasErrors()) {
            return "register";
        }

        try {
            participantService.registerParticipant(participant);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Регистрация успешна! " + participant.getName() + " зарегистрирован(а).");
            return "redirect:/success";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "register";
        }
    }

    /**
     * Show success page
     */
    @GetMapping("/success")
    public String showSuccessPage() {
        return "success";
    }

    /**
     * Delete participant
     */
    @PostMapping("/participants/{id}/delete")
    public String deleteParticipant(@PathVariable Long id, 
                                    RedirectAttributes redirectAttributes) {
        try {
            participantService.deleteParticipant(id);
            redirectAttributes.addFlashAttribute("successMessage", "Участник удален");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/participants";
    }

    /**
     * Show edit form
     */
    @GetMapping("/participants/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return participantService.getParticipantById(id)
                .map(participant -> {
                    model.addAttribute("participant", participant);
                    return "edit";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Участник не найден");
                    return "redirect:/participants";
                });
    }

    /**
     * Update participant
     */
    @PostMapping("/participants/{id}/update")
    public String updateParticipant(@PathVariable Long id,
                                   @Valid @ModelAttribute("participant") Participant participant,
                                   BindingResult bindingResult,
                                   RedirectAttributes redirectAttributes,
                                   Model model) {
        if (bindingResult.hasErrors()) {
            participant.setId(id);
            return "edit";
        }

        try {
            participantService.updateParticipant(id, participant);
            redirectAttributes.addFlashAttribute("successMessage", "Данные участника обновлены");
            return "redirect:/participants";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            participant.setId(id);
            return "edit";
        }
    }
}

