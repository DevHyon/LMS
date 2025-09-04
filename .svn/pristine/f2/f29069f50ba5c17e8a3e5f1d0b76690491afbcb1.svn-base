package kr.or.ddit.vo;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class VolVo {
	private Long volId;
	private String volLocation;
	private Long volRegistrant;
	
	// 파일그룹번호 VolFileGroupNo
	private Long volFileGroupNo;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date volCreatedAt;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date volUpdatedAt;
	
	
	private String volName;
	private String volDescription;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date volStartDate;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date volEndDate;
	
	private MultipartFile[] uploadFiles;
	
	// 봉사활동 수정화면에서 저장했을때 넘겨주는 hidden값 저장
	private Long userId;

}
