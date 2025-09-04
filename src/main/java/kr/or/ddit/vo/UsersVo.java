package kr.or.ddit.vo;

import java.util.Date;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class UsersVo {
	
	private long userId;
	private int dptId;
	private String userName;
	private String userPassword;
	private String userEmail;
	private String userRole;
	private int userPhone;
	private int userBirth;
	private String userGender;
	private int userGrade;
	private String userClass;
	private Long fileGroupNo;
	private String userCreatedAt;
	private String userUpdatedAt;
	private int userRegistrant;
	private Date userStartDate;
	private Date userLastDate;
	private String userLastLoginAt;
	private String delYn;
	
	private MultipartFile[] uploadFiles;

}
