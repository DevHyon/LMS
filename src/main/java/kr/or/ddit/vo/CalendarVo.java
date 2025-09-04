package kr.or.ddit.vo;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Data;

@Data
public class CalendarVo {
	
	private Long calId;
	private Long userId;
	private String calTitle;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date calStartDate;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date calEndDate;
	
	private Date calCreatedAt;
	private Date calUpdatedAt;

}
