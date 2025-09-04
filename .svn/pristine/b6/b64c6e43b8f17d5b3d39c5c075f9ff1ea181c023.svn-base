package kr.or.ddit.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import kr.or.ddit.vo.CalendarVo;

@Mapper
public interface CalendarMapper {

	// 로그인 학생의 일정 가져오기
	public List<CalendarVo> getEventsByUser(Long userId);

	// 일정 등록
	public int insertEvent(CalendarVo calendarVo);

	// 일정 삭제
	public int deleteEvent(Long calId);

}
