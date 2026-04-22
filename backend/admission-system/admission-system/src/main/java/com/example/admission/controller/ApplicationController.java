// 【负责人】Member B
// 【核心职责】申请提交与查询的 REST API 定义
package com.example.admission.controller;

import com.example.admission.entity.Application;
import com.example.admission.service.ApplicationService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
@SuppressWarnings("unused")
public class ApplicationController {

	private final ApplicationService applicationService;

	// TODO: Member B - 提交新申请，body 中含 programId、附件 URL 等
	@PostMapping
	public ResponseEntity<Application> submit(@RequestBody Application application) {
		return null;
	}

	// TODO: Member B - 按当前登录用户或 query 中的 userId 查询申请列表
	@GetMapping
	public ResponseEntity<List<Application>> listByUser(@RequestParam("userId") Long userId) {
		return null;
	}

}
