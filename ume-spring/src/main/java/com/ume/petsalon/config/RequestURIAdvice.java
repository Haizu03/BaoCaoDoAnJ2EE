package com.ume.petsalon.config;

import com.ume.petsalon.entity.Appointment;
import com.ume.petsalon.entity.Pet;
import com.ume.petsalon.repository.AppointmentRepository;
import com.ume.petsalon.repository.ContactRepository;
import com.ume.petsalon.repository.PetRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
@RequiredArgsConstructor
public class RequestURIAdvice {

    private final AppointmentRepository appointmentRepository;
    private final ContactRepository contactRepository;
    private final PetRepository petRepository;

    @ModelAttribute("requestURI")
    public String requestURI(HttpServletRequest request) {
        return request.getRequestURI();
    }

    @ModelAttribute("pendingAppointmentCount")
    public long pendingAppointmentCount() {
        return appointmentRepository.countByStatus(Appointment.AppointmentStatus.PENDING);
    }

    @ModelAttribute("contactCount")
    public long contactCount() {
        return contactRepository.count();
    }

    @ModelAttribute("pendingPetCount")
    public long pendingPetCount() {
        return petRepository.countByListingStatus(Pet.ListingStatus.PENDING);
    }
}
