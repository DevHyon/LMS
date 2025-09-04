package kr.or.ddit.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpServletResponse;

@RequestMapping("/file")
@Controller
public class FileController {
	
	private static final String UPLOAD_DIR = "C:/upload/";

	@GetMapping("/video/{year}/{month}/{day}/{fileName}")
	public void streamVideo(@PathVariable String year,
	                        @PathVariable String month,
	                        @PathVariable String day,
	                        @PathVariable String fileName,
	                        HttpServletResponse response) throws IOException {
	    // 실제 경로 조립
	    File file = new File(UPLOAD_DIR + year + "/" + month + "/" + day + "/" + fileName);
	    if (!file.exists()) {
	        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
	        return;
	    }

	    response.setContentType("video/mp4");
	    response.setContentLengthLong(file.length());

	    try (InputStream in = new FileInputStream(file);
	         OutputStream out = response.getOutputStream()) {
	        byte[] buffer = new byte[8192];
	        int len;
	        while ((len = in.read(buffer)) != -1) {
	            out.write(buffer, 0, len);
	        }
	    }
	}

    
}
