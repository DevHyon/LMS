package kr.or.ddit.vo;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class LecVo {
	
	private String lecId;
	private String subCode;
	private String lecProfessorName;
	private String lecSemester;
	private String classroomId;
	private Long lecCapacity;	// string으로 넘어옴
	private String lecSchedule;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date lecStartDate;	// string 으로 넘어옴
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date lecEndDate;	// string 으로 넘어옴
	
	private String lecStatus;
	private Date lecCreatedAt;
	private Date lecUpdatedAt;
	private Long lecRegistrant;	// string 으로 넘어옴
	private Long lecDays;		// string 으로 넘어옴
	
	private String subName;
	private String deptName;
	private String deptCode;
	
	private String subCredit;
	private String subType;
	
	private MultipartFile[] uploadFiles;	// string 으로 넘어옴
	private long fileGroupNo;
	

}
