package kr.or.ddit.controller;

import java.security.Principal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import kr.or.ddit.service.CalendarService;
import kr.or.ddit.vo.CalendarVo;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/calendar/events")
public class CalendarController {
	
	@Autowired
	private CalendarService calendarService;
	
	// 1. 로그인 학생의 일정 조회
    @GetMapping
    public List<Map<String, Object>> getEvents(Principal principal) {
        Long userId = Long.parseLong(principal.getName()); 
        List<CalendarVo> events = calendarService.getEventsByUser(userId);
        
        List<Map<String, Object>> result = new ArrayList<>();
        for (CalendarVo ev : events) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", ev.getCalId());               // 일정 PK
            map.put("title", ev.getCalTitle());         // 일정 제목
            map.put("start", ev.getCalStartDate());     // 시작일
            map.put("end", ev.getCalEndDate());         // 종료일 (없으면 생략 가능)
            map.put("allDay", true);
            result.add(map);
        }
        return result; // JSON 자동 변환됨
    }

    // 2. 일정 등록
    @PostMapping
    public ResponseEntity<String> insertEvent(@RequestBody CalendarVo calendarVo, Principal principal) {
    	log.info("sdfsddfsdfsddf");
        Long userId = Long.parseLong(principal.getName());
        calendarVo.setUserId(userId);
        int result = calendarService.insertEvent(calendarVo);
        log.info("insertEvent -> result : " + result);
        
        return ResponseEntity.ok("success");
    }

    // 3. 일정 삭제
    @DeleteMapping("/{calId}")
    public ResponseEntity<String> deleteEvent(@PathVariable("calId") Long calId, Principal principal) {
    	
        int result = calendarService.deleteEvent(calId);
        log.info("deleteEvent -> result : " + result);
        
        return ResponseEntity.ok("success");
    }

}
