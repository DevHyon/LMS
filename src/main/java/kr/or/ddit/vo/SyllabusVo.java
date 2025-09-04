package kr.or.ddit.vo;

import java.util.Date;

import lombok.Data;

@Data
public class SyllabusVo {
	
	private int sylId;
	private String lecId;
	private Long fileGroupNo;
	private Date sylCreatedAt;
	private Date sylUpdatedAt;

}
