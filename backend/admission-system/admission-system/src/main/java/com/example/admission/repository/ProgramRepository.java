// 【负责人】Member A
// 【核心职责】Program 实体的数据访问层
package com.example.admission.repository;

import com.example.admission.entity.Program;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProgramRepository extends JpaRepository<Program, Long> {
}
