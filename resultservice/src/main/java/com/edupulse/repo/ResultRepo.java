package com.edupulse.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.edupulse.model.Result;

public interface ResultRepo
        extends JpaRepository<Result, Long> {

    List<Result> findByStudentId(Long studentId);
}