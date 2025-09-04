package kr.or.ddit.service;

import java.util.List;

import kr.or.ddit.vo.CalendarVo;

public interface CalendarService {

	// 로그인 학생의 일정 가져오기
	public List<CalendarVo> getEventsByUser(Long userId);

	// 일정 등록
	public int insertEvent(CalendarVo calendarVo);

	// 일정 삭제
	public int deleteEvent(Long calId);

}
