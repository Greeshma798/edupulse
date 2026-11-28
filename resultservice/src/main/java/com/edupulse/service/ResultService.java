package com.edupulse.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.edupulse.model.Result;
import com.edupulse.repo.ResultRepo;

@Service
public class ResultService {

    private final ResultRepo repository;

    public ResultService(ResultRepo repository) {
        this.repository = repository;
    }

    public Result addResult(Result result) {

        result.setGrade(calculateGrade(result.getMarks()));

        return repository.save(result);
    }

    public List<Result> getResults(Long studentId) {

        return repository.findByStudentId(studentId);
    }
    public Result updateResult(Long id, Result updatedResult) {

        Result existingResult = repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Result not found with id: " + id));

        existingResult.setStudentId(updatedResult.getStudentId());
        existingResult.setSubject(updatedResult.getSubject());
        existingResult.setMarks(updatedResult.getMarks());
        existingResult.setGrade(updatedResult.getGrade());

        return repository.save(existingResult);
    }

    private String calculateGrade(double marks) {

        if (marks >= 90) {
			return "A+";
		} else if (marks >= 80) {
			return "A";
		} else if (marks >= 70) {
			return "B";
		} else if (marks >= 60) {
			return "C";
		} else if (marks >= 50) {
			return "D";
		} else {
			return "F";
		}
    }
}