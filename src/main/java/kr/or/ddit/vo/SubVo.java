package kr.or.ddit.vo;

import java.util.Date;

import lombok.Data;

@Data
public class SubVo {
	
	private String subCode;
	private String deptCode;
	private String deptName;	// 학과명 가져오려고
	private String subName;
	private int subCredit;
	private String subType;
	private String subDescription;
	private String semesterOffered;
	private Date subjectsCreatedAt;
	private Date subjectsUpdatedAt;
	private Long subRegistrant;
	private String subStatus;

}
