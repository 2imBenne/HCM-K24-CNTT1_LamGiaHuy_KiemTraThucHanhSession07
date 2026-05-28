package com.hcmk24cntt1_lamgiahuy_kiemtrathuchanhsession07.repository;

import com.hcmk24cntt1_lamgiahuy_kiemtrathuchanhsession07.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
