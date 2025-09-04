package kr.or.ddit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import kr.or.ddit.service.CourseRegistrationService;

@Configuration
@EnableScheduling
public class EnrStatusScheduler {
	
	@Autowired
	private CourseRegistrationService courseRegistrationService;
	
	// 매일 새벽 2시에 실행
	@Scheduled(cron = "0 0 2 * * *")
	public void runUpdateTasking() {
		courseRegistrationService.updateEnrStatusToTasking();
	}

}
