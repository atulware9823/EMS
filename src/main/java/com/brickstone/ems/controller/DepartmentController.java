package com.brickstone.ems.controller;

import com.brickstone.ems.dto.DepartmentDto;
import com.brickstone.ems.service.DepartmentService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("api/department")
public class DepartmentController {

    private DepartmentService departmentService;

    @PostMapping("create")
    public ResponseEntity<DepartmentDto> createDepartment(@RequestBody DepartmentDto departmentDto){
        return new ResponseEntity<>(departmentService.createDepartment(departmentDto), HttpStatus.CREATED);
    }

    @GetMapping("get/{id}")
    public ResponseEntity<DepartmentDto> getById(@PathVariable Long id){
        return ResponseEntity.ok(departmentService.getDepartmentByID(id));
    }

    @GetMapping("all")
    public ResponseEntity<List<DepartmentDto>> getAll(){
        return ResponseEntity.ok(departmentService.getAllDepartment());
    }

    @PutMapping("update/{id}")
    public ResponseEntity<DepartmentDto> update(@PathVariable Long id,
                                                @RequestBody DepartmentDto departmentDto){
        return ResponseEntity.ok(departmentService.updateDepartment(id, departmentDto));
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        departmentService.deleteDepartment(id);
        return ResponseEntity.ok("Department deleted");
    }
}
