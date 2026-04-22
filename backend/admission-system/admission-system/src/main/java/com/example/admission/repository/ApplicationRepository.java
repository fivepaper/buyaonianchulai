// 【负责人】Member B
// 【核心职责】Application 实体的数据访问层
package com.example.admission.repository;

import com.example.admission.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
}
