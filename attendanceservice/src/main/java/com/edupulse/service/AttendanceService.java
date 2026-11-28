package com.edupulse.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.edupulse.client.StudentClient;
import com.edupulse.model.Attendance;
import com.edupulse.repo.AttendanceRepo;

@Service
public class AttendanceService {

    private final AttendanceRepo repository;
    private final StudentClient studentClient;

    public AttendanceService(
            AttendanceRepo repository,
            StudentClient studentClient) {

        this.repository = repository;
        this.studentClient = studentClient;
    }

    public Attendance markAttendance(Attendance attendance) {

        // Check whether student exists
        studentClient.getStudent(attendance.getStudentId());

        return repository.save(attendance);
    }

    public List<Attendance> getAttendance(Long studentId) {

        return repository.findByStudentId(studentId);
    }

    public double getAttendancePercentage(Long studentId) {

        List<Attendance> records =
                repository.findByStudentId(studentId);

        if (records.isEmpty()) {
            return 0;
        }

        long present = records.stream()
                .filter(a -> "PRESENT".equalsIgnoreCase(a.getStatus()))
                .count();

        return (present * 100.0) / records.size();
    }
}