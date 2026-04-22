// 【负责人】Member A
// 【核心职责】专业相关 REST API 定义
package com.example.admission.controller;

import com.example.admission.entity.Program;
import com.example.admission.service.ProgramService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/programs")
@RequiredArgsConstructor
@SuppressWarnings("unused")
public class ProgramController {

	private final ProgramService programService;

	// TODO: Member A - 调用 programService 并包装为 ResponseEntity
	@GetMapping
	public ResponseEntity<List<Program>> listPrograms() {
		return null;
	}

	// TODO: Member A - 按 id 返回专业详情
	@GetMapping("/{id}")
	public ResponseEntity<Program> getProgram(@PathVariable("id") Long id) {
		return null;
	}

	// TODO: Member A - 创建专业（仅管理员场景下需鉴权）
	@PostMapping
	public ResponseEntity<Program> createProgram(@RequestBody Program program) {
		return null;
	}

}
