package com.ume.petsalon.service;

import com.ume.petsalon.entity.*;
import com.ume.petsalon.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;

    public List<Appointment> findByCustomerId(Long customerId) {
        return appointmentRepository.findByCustomerIdOrderByCreatedAtDesc(customerId);
    }

    public Optional<Appointment> findById(Long id) {
        return appointmentRepository.findById(id);
    }

    public Optional<Appointment> findWithDetailsById(Long id) {
        return appointmentRepository.findWithDetailsById(id);
    }

    public List<Appointment> findAll() {
        return appointmentRepository.findAll();
    }

    @Transactional
    public Appointment create(User customer, Staff staff, Pet pet,
            LocalDate date, LocalTime startTime,
            List<ServiceEntity> serviceEntities,
            String notes) {
        BigDecimal total = BigDecimal.ZERO;
        for (var s : serviceEntities) {
            total = total.add(s.getPrice());
        }

        Appointment apt = Appointment.builder()
                .customer(customer)
                .staff(staff)
                .pet(pet)
                .appointmentDate(date)
                .startTime(startTime)
                .totalAmount(total)
                .finalAmount(total)
                .notes(notes)
                .build();

        Appointment saved = appointmentRepository.save(apt);

        List<com.ume.petsalon.entity.AppointmentService> services = new java.util.ArrayList<>();
        for (var s : serviceEntities) {
            com.ume.petsalon.entity.AppointmentService as = com.ume.petsalon.entity.AppointmentService.builder()
                    .appointment(saved)
                    .service(s)
                    .serviceName(s.getName())
                    .price(s.getPrice())
                    .duration(s.getDurationMinutes())
                    .build();
            services.add(as);
        }
        saved.setServices(services);
        return appointmentRepository.save(saved);
    }

    @Transactional
    public Appointment updateStatus(Long id, Appointment.AppointmentStatus status, String cancelReason) {
        Appointment apt = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lịch hẹn"));
        apt.setStatus(status);
        if (cancelReason != null)
            apt.setCancelReason(cancelReason);
        return appointmentRepository.save(apt);
    }

    public void deleteById(Long id) {
        appointmentRepository.deleteById(id);
    }
}
