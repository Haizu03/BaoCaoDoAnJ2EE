package com.ume.petsalon.repository;

import com.ume.petsalon.entity.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StaffRepository extends JpaRepository<Staff, Long> {
    List<Staff> findByStatus(Staff.StaffStatus status);
}
