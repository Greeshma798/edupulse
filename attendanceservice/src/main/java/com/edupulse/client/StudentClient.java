package com.edupulse.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "studentservice")
public interface StudentClient {

    @GetMapping("/students/{id}")
    Object getStudent(@PathVariable Long id);
}