package com.edupulse.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.edupulse.model.Attendance;

public interface AttendanceRepo
        extends JpaRepository<Attendance, Long> {

    List<Attendance> findByStudentId(Long studentId);
}