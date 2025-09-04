package kr.or.ddit.vo;

import java.util.Date;

import lombok.Data;

@Data
public class FileDetailVo {
	
	private int fileId;
	private Long fileGroupNo;
	private String fileOriginalName;
	private String fileSaveName;
	private String fileSaveLocation;
	private long fileSize;
	private String fileExt;
	private String fileMime;
	private Date fileSaveDate;
	private int fileDowncount;
	
}
