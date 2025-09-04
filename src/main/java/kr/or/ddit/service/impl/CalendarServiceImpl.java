package kr.or.ddit.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.or.ddit.mapper.CalendarMapper;
import kr.or.ddit.service.CalendarService;
import kr.or.ddit.vo.CalendarVo;

@Service
public class CalendarServiceImpl implements CalendarService {
	
	@Autowired
	private CalendarMapper calendarMapper;

	@Override
	public List<CalendarVo> getEventsByUser(Long userId) {
		return this.calendarMapper.getEventsByUser(userId);
	}

	@Override
	public int insertEvent(CalendarVo calendarVo) {
		return this.calendarMapper.insertEvent(calendarVo);
	}

	@Override
	public int deleteEvent(Long calId) {
		return this.calendarMapper.deleteEvent(calId);
	}

}
