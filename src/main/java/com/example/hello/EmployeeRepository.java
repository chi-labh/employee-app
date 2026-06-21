package com.example.hello;

import org.springframework.data.jpa.repository.JpaRepository;

// DB操作を全自動でやってくれる魔法のインターフェース
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}