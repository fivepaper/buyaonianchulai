// 【负责人】Member A
// 【核心职责】全局异常到 HTTP 响应的映射
package com.example.admission.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	// TODO: Member A - 将异常体系统一为 ProblemDetail 或错误码 JSON
	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleException(Exception ex) {
		return null;
	}

}
