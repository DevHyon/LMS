package kr.or.ddit.vo;

import java.util.List;

import lombok.Data;

@Data
public class FileGroupVo {
	
	private Long fileGroupNo;
	private String fileGroupCreatedAt;
	private String fileGroupDel;
	
	//FILE_GROUP : FILE_DETAIL = 1 : N
		private List<FileDetailVo> fileDetailVoList;

}
