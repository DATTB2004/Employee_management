package com.example.lesson4142project.service;

import com.example.lesson4142project.handler.BusinessException;
import com.example.lesson4142project.model.Department;
import com.example.lesson4142project.repository.DepartmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Department> getDepartmentList() {
        return departmentRepository.findAll();
    }

    public Department createNewDepartment(Department department) {
        Department de = departmentRepository.findByDepartmentCode(department.getDepartmentCode());
        if (de != null) {
            throw new BusinessException("Bản ghi đã tồn tại", 500);
        }
        departmentRepository.save(department);
        return department;
    }
}
