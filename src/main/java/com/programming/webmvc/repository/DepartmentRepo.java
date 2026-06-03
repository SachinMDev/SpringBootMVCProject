package com.programming.webmvc.repository;

import com.programming.webmvc.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepo extends JpaRepository<Department,Integer> {

    public List<Department> findAll();

    public void deleteById(Integer id);

    public Department getById(Integer id);

}
