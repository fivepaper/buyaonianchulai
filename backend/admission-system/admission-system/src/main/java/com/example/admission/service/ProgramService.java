// 【负责人】Member A
// 【核心职责】专业数据查询与创建的应用服务（接口由实现类完成业务）
package com.example.admission.service;

import com.example.admission.entity.Program;
import java.util.List;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;

@Service
public class ProgramService {

	// TODO: Member A - 使用 ProgramRepository 实现分页或全量查询
	public List<Program> getAllPrograms() {
		return null;
	}

	// TODO: Member A - 按主键查询，未找到时返回 null 或抛业务异常
	@Nullable
	public Program getProgramById(Long id) {
		return null;
	}

	// TODO: Member A - 持久化前校验与配额等业务规则
	public Program createProgram(Program program) {
		return null;
	}

}
