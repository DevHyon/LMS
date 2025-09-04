package kr.or.ddit.vo;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class LecNoticeVo {
	
	private Long lecNoticeNo;
	private String lecId;
	private Long userId;
	private Long fileGroupNo;
	private String lecTitle;
	private String lecContent;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date lecCreatedAt;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date lecUpdatedAt;
	
	private MultipartFile[] uploadFiles;
	
	// 강의별 공지사항 작성자 이름
	private String userName;
	
	// 조회수
	private Long cnt;

}
