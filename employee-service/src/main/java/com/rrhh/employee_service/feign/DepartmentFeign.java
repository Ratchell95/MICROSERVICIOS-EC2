package com.rrhh.employee_service.feign;

import com.rrhh.employee_service.dto.DepartmentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "DepartmentFeign", url = "${department.url}")
public interface DepartmentFeign {


    @GetMapping("/api/departments")
    List<DepartmentDTO> getAllDepartments();

    @GetMapping("/api/departments/{id}")
    DepartmentDTO getDepartmentById(@PathVariable("id") Long id);
}
