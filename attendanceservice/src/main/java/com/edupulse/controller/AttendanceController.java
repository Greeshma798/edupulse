package com.edupulse.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edupulse.model.Attendance;
import com.edupulse.service.AttendanceService;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    
    @PostMapping
    public Attendance markAttendance(
            @RequestBody Attendance attendance) {

        return service.markAttendance(attendance);
    }

    @GetMapping("/{studentId}")
    public List<Attendance> getAttendance(
            @PathVariable Long studentId) {

        return service.getAttendance(studentId);
    }

    @GetMapping("/{studentId}/percentage")
    public double getPercentage(
            @PathVariable Long studentId) {

        return service.getAttendancePercentage(studentId);
    }
}