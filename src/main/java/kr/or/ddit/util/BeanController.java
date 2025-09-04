package kr.or.ddit.util;

import org.springframework.stereotype.Component;

//스프링에서 자바빈으로 미리 등록해줌
@Component
public class BeanController {
	
	//파일이 업로드 되는 윈도 경로
	private String uploadFolder = "C:\\upload";

	public String getUploadFolder() {
		return uploadFolder;
	}
	
}
