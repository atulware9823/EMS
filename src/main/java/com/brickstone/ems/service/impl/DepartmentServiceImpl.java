package com.brickstone.ems.service.impl;

import com.brickstone.ems.dto.DepartmentDto;
import com.brickstone.ems.entity.Department;
import com.brickstone.ems.exception.ResourceNotFoundException;
import com.brickstone.ems.mapper.DepartmentMapper;
import com.brickstone.ems.repository.DepartmentRepository;
import com.brickstone.ems.service.DepartmentService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@AllArgsConstructor
@Service
public class DepartmentServiceImpl implements DepartmentService {

    private DepartmentRepository departmentRepository;

    @Override
    public DepartmentDto createDepartment(DepartmentDto departmentDto) {
        Department department = DepartmentMapper.mapToDepartment(departmentDto);
        return DepartmentMapper.mapToDepartmentDto(departmentRepository.save(department));
    }

    @Override
    public DepartmentDto getDepartmentByID(Long id) {
        Department department = departmentRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException("Department not available with this id:"+id));
        return DepartmentMapper.mapToDepartmentDto((department));
    }

    @Override
    public List<DepartmentDto> getAllDepartment() {
        List<Department> departments = departmentRepository.findAll();
        return departments.stream()
                .map(DepartmentMapper::mapToDepartmentDto)
                .toList();
    }

    @Override
    public DepartmentDto updateDepartment(Long id, DepartmentDto departmentDto) {
        Department department = departmentRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Department not found")
        );
        department.setDepartmentName(departmentDto.getDepartmentName());
        department.setDepartmentDescription(departmentDto.getDepartmentDescription());
        Department savedDepartment = departmentRepository.save(department);
        return DepartmentMapper.mapToDepartmentDto(savedDepartment);
    }

    @Override
    public void deleteDepartment(Long id) {
        Department department = departmentRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Department not exist")
        );
        departmentRepository.delete(department);
    }
}
