// 【负责人】Member B
// 【核心职责】简历等附件的上传、存储与 URL 回写
package com.example.admission.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class DocumentService {

	// TODO: Member B - 将 MultipartFile 落盘或对象存储并返回可访问地址
	public String uploadDocument(MultipartFile file) {
		return null;
	}

}
