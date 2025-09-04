package kr.or.ddit.vo;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class LecContentVo {
	
	private Long contentId;
	private String lecId;
	private int weekNo;
	private String contentType;
	private String conTitle;
	private String conDescription;
	private Long fileGroupNo;
	private int conDuration;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date conDueStartDate;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date conDueEndDate;
	
	private Date conCreatedAt;
	private Date conUpdatedAt;
	
	
	private MultipartFile[] uploadFiles;
	
	// 교수이름 가져오기
	private String lecProfessorName;
	
	
	
	
}
