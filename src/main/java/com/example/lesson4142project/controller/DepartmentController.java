package com.example.lesson4142project.controller;

import com.example.lesson4142project.model.Department;
import com.example.lesson4142project.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/departments")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @GetMapping("")
    public String departmentList(Model model) {
        List<Department> departmentList = departmentService.getDepartmentList();
        model.addAttribute("departmentList", departmentList);
        return "department/department";
    }

    @PostMapping("")
    public ResponseEntity<Object> createNewDepartment(Department department) {
        return new ResponseEntity<>(departmentService.createNewDepartment(department), HttpStatus.OK);
    }
}
