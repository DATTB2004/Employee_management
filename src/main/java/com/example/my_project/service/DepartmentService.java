package com.example.my_project.service;

import com.example.my_project.handler.BusinessException;
import com.example.my_project.model.Department;
import com.example.my_project.repository.DepartmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@SuppressWarnings("unused")
public class DepartmentService {
    // logger may be used later for debugging; suppress unused warning for now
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
