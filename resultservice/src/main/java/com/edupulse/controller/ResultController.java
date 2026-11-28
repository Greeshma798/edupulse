package com.edupulse.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edupulse.model.Result;
import com.edupulse.service.ResultService;

@RestController
@RequestMapping("/results")
public class ResultController {

    private final ResultService service;

    public ResultController(ResultService service) {
        this.service = service;
    }

    @PostMapping
    public Result addResult(@RequestBody Result result) {
        return service.addResult(result);
    }

    @GetMapping("/{studentId}")
    public List<Result> getResults(@PathVariable Long studentId) {
        return service.getResults(studentId);
    }

    @PutMapping("/{id}")
    public Result updateResult(
            @PathVariable Long id,
            @RequestBody Result result) {

        return service.updateResult(id, result);
    }
}