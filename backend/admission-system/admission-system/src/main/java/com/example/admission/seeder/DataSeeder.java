// 【负责人】Member D
// 【核心职责】本地与压测环境种子数据，启动时注入示例 Program 与 Application
package com.example.admission.seeder;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

	@Override
	public void run(String... args) {
		// TODO: Member D - 使用 Faker 循环插入测试用的 Program 和 Application 数据
	}

}
