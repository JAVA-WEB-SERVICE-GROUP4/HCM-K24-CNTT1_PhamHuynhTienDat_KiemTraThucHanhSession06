package com.k24.demohcmk24cntt1_phamhuynhtiendat_kiemtrathuchanhsession06.repository;

import com.k24.demohcmk24cntt1_phamhuynhtiendat_kiemtrathuchanhsession06.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
