// 【负责人】Member B
// 【核心职责】申请提交与按用户查询申请列表
package com.example.admission.service;

import com.example.admission.entity.Application;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ApplicationService {

	// TODO: Member B - 写入申请、生成 resumeUrl 与状态流转
	public Application submitApplication(Application application) {
		return null;
	}

	// TODO: Member B - 按 userId 查询该用户全部申请
	public List<Application> getApplicationsByUserId(Long userId) {
		return null;
	}

}
