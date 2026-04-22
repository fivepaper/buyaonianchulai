// 【负责人】Member C
// 【核心职责】管理端审核相关 REST API 定义
package com.example.admission.controller;

import com.example.admission.entity.Application;
import com.example.admission.service.ReviewService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/reviews")
@RequiredArgsConstructor
@SuppressWarnings("unused")
public class ReviewController {

	private final ReviewService reviewService;

	// TODO: Member C - 某专业下待审核申请
	@GetMapping("/pending")
	public ResponseEntity<List<Application>> pendingByProgram(
			@RequestParam("programId") Long programId) {
		return null;
	}

	// TODO: Member C - 更新指定申请为通过或拒绝
	@PatchMapping("/{id}/status")
	public ResponseEntity<Application> updateStatus(
			@PathVariable("id") Long applicationId,
			@RequestParam("status") String newStatus) {
		return null;
	}

}
