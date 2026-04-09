package com.ume.petsalon.service;

import com.ume.petsalon.entity.*;
import com.ume.petsalon.repository.AppointmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AppointmentServiceTest {

    @Mock
    private AppointmentRepository appointmentRepository;

    @InjectMocks
    private AppointmentService appointmentService;

    private User customer;
    private Appointment appointment;

    @BeforeEach
    void setUp() {
        customer = User.builder()
                .id(1L)
                .email("test@example.com")
                .fullName("Nguyen Van A")
                .build();

        appointment = Appointment.builder()
                .id(1L)
                .customer(customer)
                .appointmentDate(LocalDate.of(2026, 4, 1))
                .startTime(LocalTime.of(10, 0))
                .totalAmount(new BigDecimal("500000"))
                .finalAmount(new BigDecimal("500000"))
                .status(Appointment.AppointmentStatus.PENDING)
                .build();
    }

    @Test
    void findByCustomerId_shouldReturnAppointments() {
        when(appointmentRepository.findByCustomerIdOrderByCreatedAtDesc(1L))
                .thenReturn(List.of(appointment));

        List<Appointment> result = appointmentService.findByCustomerId(1L);

        assertEquals(1, result.size());
    }

    @Test
    void findById_shouldReturnAppointment() {
        when(appointmentRepository.findById(1L)).thenReturn(Optional.of(appointment));

        Optional<Appointment> result = appointmentService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
    }

    @Test
    void findAll_shouldReturnAllAppointments() {
        when(appointmentRepository.findAll()).thenReturn(List.of(appointment));

        List<Appointment> result = appointmentService.findAll();

        assertEquals(1, result.size());
    }

    @Test
    void create_shouldCalculateTotalAndSave() {
        ServiceEntity svc1 = new ServiceEntity();
        svc1.setId(1L);
        svc1.setName("Service 1");
        svc1.setPrice(new BigDecimal("200000"));
        svc1.setDurationMinutes(30);

        ServiceEntity svc2 = new ServiceEntity();
        svc2.setId(2L);
        svc2.setName("Service 2");
        svc2.setPrice(new BigDecimal("300000"));
        svc2.setDurationMinutes(45);

        List<ServiceEntity> services = new ArrayList<>(List.of(svc1, svc2));

        when(appointmentRepository.save(any(Appointment.class))).thenAnswer(inv -> {
            Appointment a = inv.getArgument(0);
            a.setId(1L);
            return a;
        });

        Appointment result = appointmentService.create(customer, null, null,
                LocalDate.of(2026, 4, 1), LocalTime.of(10, 0), services, "Ghi chú");

        assertNotNull(result);
        assertEquals(new BigDecimal("500000"), result.getTotalAmount());
        verify(appointmentRepository, times(2)).save(any(Appointment.class));
    }

    @Test
    void updateStatus_shouldUpdateAndSave() {
        when(appointmentRepository.findById(1L)).thenReturn(Optional.of(appointment));
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(appointment);

        Appointment result = appointmentService.updateStatus(1L,
                Appointment.AppointmentStatus.CONFIRMED, null);

        assertEquals(Appointment.AppointmentStatus.CONFIRMED, result.getStatus());
    }

    @Test
    void updateStatus_cancelledWithReason() {
        when(appointmentRepository.findById(1L)).thenReturn(Optional.of(appointment));
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(appointment);

        Appointment result = appointmentService.updateStatus(1L,
                Appointment.AppointmentStatus.CANCELLED, "Khách hủy");

        assertEquals(Appointment.AppointmentStatus.CANCELLED, result.getStatus());
        assertEquals("Khách hủy", result.getCancelReason());
    }

    @Test
    void updateStatus_shouldThrowWhenNotFound() {
        when(appointmentRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> appointmentService.updateStatus(999L, Appointment.AppointmentStatus.CONFIRMED, null));
    }

    @Test
    void deleteById_shouldCallRepository() {
        appointmentService.deleteById(1L);

        verify(appointmentRepository).deleteById(1L);
    }
}
