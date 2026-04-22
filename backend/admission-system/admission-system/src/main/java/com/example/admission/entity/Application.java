// 【负责人】Member B
// 【核心职责】申请人递交记录 JPA 实体，关联用户与项目等字段
package com.example.admission.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "applications")
@Getter
@Setter
@NoArgsConstructor
public class Application {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "user_id", nullable = false)
	private Long userId;

	@Column(name = "program_id", nullable = false)
	private Long programId;

	@Column(nullable = false, length = 32)
	private String status;

	@Column(name = "resume_url", length = 1024)
	private String resumeUrl;

}
