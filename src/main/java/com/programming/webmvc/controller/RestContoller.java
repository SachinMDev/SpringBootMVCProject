package com.programming.webmvc.controller;

import com.programming.webmvc.entity.Department;
import com.programming.webmvc.exception.ApplicationException;
import com.programming.webmvc.exception.DepartmentNotFoundException;
import com.programming.webmvc.exception.IncorrectRequestBodyException;
import com.programming.webmvc.repository.DepartmentRepo;

import io.micrometer.common.util.StringUtils;import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/departments")
public class RestContoller {

    @Autowired
    DepartmentRepo repo;

    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments(){
        List<Department> departments = repo.findAll();
        return new ResponseEntity<>(departments, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDepartmentById(@PathVariable String id) throws IncorrectRequestBodyException, DepartmentNotFoundException {

        if(StringUtils.isNotBlank(id)){
            Department department = repo.getById(Integer.valueOf(id));
            if(ObjectUtils.isEmpty(department)){
                throw new DepartmentNotFoundException(id);
            }
            return new ResponseEntity<>(department,HttpStatus.OK);
        }else{
            throw new IncorrectRequestBodyException("Department ID is BLANK or NULL");
        }
    }

    @PostMapping
    public ResponseEntity<?> addDepartment(@RequestBody Department department){
        try{
            if(!ObjectUtils.isEmpty(department)){
                repo.save(department);
                return new ResponseEntity<>(department,HttpStatus.CREATED);
            }else{
                throw new IncorrectRequestBodyException("Department Object is Empty");
            }
        }catch(Exception e){
            return new ResponseEntity<>("Exception occured while adding department",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping
    public ResponseEntity<?> editDepartment(@RequestBody Department department){
        try{
            if(!ObjectUtils.isEmpty(department)){
                Integer id  = department.getId();
                Department existingDepartment = repo.getById(id);
                if(ObjectUtils.isEmpty(existingDepartment)){
                existingDepartment.setTitle(department.getTitle());
                existingDepartment.setActive(department.getActive());
                existingDepartment.setCreatedAt(new Date());
                repo.save(existingDepartment);
                }else{
                    throw new DepartmentNotFoundException(id.toString());
                }
                return new ResponseEntity<>(department,HttpStatus.ACCEPTED);
            }else{
                return new ResponseEntity<>("Department Object is Empty",HttpStatus.BAD_REQUEST);
            }
        }catch(Exception e){
            return new ResponseEntity<>("Exception occured while updating department",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDepartment(@PathVariable String id) throws ApplicationException {
        try{
            if(StringUtils.isNotBlank(id)){
                repo.deleteById(Integer.valueOf(id));
                    return new ResponseEntity<>("Document deleted successfully",HttpStatus.OK);
            }
            throw new IncorrectRequestBodyException("Deparment Id is NULL or BLANK");
        }catch (Exception ex){
            throw new ApplicationException("Exception occured while removing department");
        }

    }
}
