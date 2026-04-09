package com.ume.petsalon.repository;

import com.ume.petsalon.entity.Appointment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    Page<Appointment> findByCustomerId(Long customerId, Pageable pageable);

    @EntityGraph(attributePaths = { "customer", "staff", "pet", "services" })
    List<Appointment> findByCustomerIdOrderByCreatedAtDesc(Long customerId);

    long countByStatus(Appointment.AppointmentStatus status);

    @EntityGraph(attributePaths = { "customer", "staff", "pet", "services" })
    List<Appointment> findByAppointmentDateOrderByStartTimeAsc(LocalDate date);

    @EntityGraph(attributePaths = { "customer", "staff", "pet", "services" })
    List<Appointment> findTop10ByOrderByCreatedAtDesc();

    @EntityGraph(attributePaths = { "customer", "staff", "pet", "services" })
    List<Appointment> findAllByOrderByCreatedAtDesc();

    @EntityGraph(attributePaths = { "customer", "staff", "pet", "services" })
    Optional<Appointment> findWithDetailsById(Long id);
}
