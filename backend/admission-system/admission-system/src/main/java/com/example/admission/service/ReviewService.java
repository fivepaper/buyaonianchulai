// 【负责人】Member C
// 【核心职责】管理端待审列表与申请状态更新
package com.example.admission.service;

import com.example.admission.entity.Application;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {

	// TODO: Member C - 按 programId 查询待审核申请
	public List<Application> getPendingApplicationsByProgram(Long programId) {
		return null;
	}

	// TODO: Member C - 更新申请状态并记录操作者与时间
	public Application updateApplicationStatus(Long applicationId, String newStatus) {
		return null;
	}

}
