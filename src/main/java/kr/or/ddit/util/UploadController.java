package kr.or.ddit.util;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.multipart.MultipartFile;

import kr.or.ddit.mapper.FileMapper;
import kr.or.ddit.vo.FileDetailVo;
import kr.or.ddit.vo.FileGroupVo;
import lombok.extern.slf4j.Slf4j;

//자바빈으로 미리 등록
@Slf4j
@Controller
public class UploadController {

	@Autowired
	FileMapper fileMapper;

	// 업로드 경로 C:\\upload
	@Autowired
	BeanController beanController;

	// 파일업로드
	public long multiImageUpload(MultipartFile[] multipartFiles) {
		long fileGroupNo = 0L;

		String pictureUrl = "";// 웹 경로
		int seq = 1; 
		int result = 0;

		FileGroupVo fileGroupVo = new FileGroupVo();

		result += this.fileMapper.insertFileGroup(fileGroupVo);

		log.info("multiImageUpload -> insertFileGroup insert 성공여부 result : " + result);

		// selectKey 태그에 의해 fileGropuNo가 채워짐
		fileGroupNo = fileGroupVo.getFileGroupNo();

		// MultipartFile[] multipartFiles
		for (MultipartFile multipartFile : multipartFiles) {

			log.info("이미지 파일 명 : " + multipartFile.getOriginalFilename());
			log.info("이미지 크기 : " + multipartFile.getSize());

			// MIME(Multipurpose Internet Mail Extensions) : 문서, 파일 또는 바이트 집합의 성격과 형식. 표준화
			// .jpg / .jpeg의 MIME 타입 : image/jpeg
			log.info("MIME 타입 : " + multipartFile.getContentType());

			// 서버측 업로드 대상 폴더 "C:\\upload"
			log.info("uploadFolder : " + this.beanController.getUploadFolder());

			// 연월일 폴더 생성 설계
			// C:\\upload \\ 2025\\06\\19
			File uploadPath = new File(this.beanController.getUploadFolder(), getFolder());
			// 연월일 폴더 생성 실행
			if (uploadPath.exists() == false) {
				uploadPath.mkdirs();
			}

			// 파일명
			String uploadFileName = multipartFile.getOriginalFilename();

			// 같은 날 같은 이미지 업로드 시 파일 중복 방지 시작----------------
			// java.util.UUID => 랜덤값 생성
			UUID uuid = UUID.randomUUID();

			// 원래의 파일 이름과 구분하기 위해 _를 붙임(sdafjasdlfksadj_개똥이.jpg)
			uploadFileName = uuid.toString() + "_" + uploadFileName;
			// 같은 날 같은 이미지 업로드 시 파일 중복 방지 끝----------------

			log.info("saveFile : " + uploadPath + "\\" + uploadFileName);

			// 파일업로드 설계
			// , : \\ (파일 세퍼레이터)
			// uploadFolder : C:\\upload\\2025\\06\\19 + \\ + asdfljk_개똥이.jpg
			File saveFile = new File(uploadPath, uploadFileName);

			try {
				// 2.파일 복사 실행(설계대로)
				// 스프링파일객체.transferTo(설계)
				multipartFile.transferTo(saveFile);
			} catch (IllegalStateException | IOException e) {
				log.error(e.getMessage());
			}

			// 웹경로
			// getFolder() : 2025\\06\\19
			pictureUrl = "/" + getFolder().replace("\\", "/") + "/" + uploadFileName;

			// 2. FILE_DETAIL 테이블에 insert(첨부파일의 개수만큼 실행)
			FileDetailVo fileDetailVo = new FileDetailVo();
			
			fileDetailVo.setFileGroupNo(fileGroupVo.getFileGroupNo());
			fileDetailVo.setFileId(seq++);// 1 후 2로 증가
			fileDetailVo.setFileOriginalName(multipartFile.getOriginalFilename());
			fileDetailVo.setFileSaveName(uploadFileName);// UUID + "_" + 파일명
			fileDetailVo.setFileSaveLocation(pictureUrl);// /2025/06/19/asdflf_개똥이.jpg
			fileDetailVo.setFileSize(multipartFile.getSize());

			fileDetailVo.setFileExt(multipartFile.getOriginalFilename()
					.substring(multipartFile.getOriginalFilename().lastIndexOf(".") + 1));// jpg(확장자)
			fileDetailVo.setFileMime(multipartFile.getContentType());// MIME 타입
			fileDetailVo.setFileSaveDate(null);// sysdate로 처리
			fileDetailVo.setFileDowncount(0);

			log.info("multiImageUpload -> fileDetailVO : " + fileDetailVo);
			// FILE_DETAIL 테이블에 insert
			result += this.fileMapper.insertFileDetail(fileDetailVo);
		} // end for
			// 끝 ///
		return fileGroupNo;
	}
	
	// FileGroupNo 가 없을때(update할 때)
	public long multiImageUploadUpdate1(MultipartFile[] multipartFiles) {
		long fileGroupNo = 0L;

		String pictureUrl = "";// 웹 경로
		int result = 0;
		
		// 1. FILE_GROUP 테이블에 insert(1회 실행)
		FileGroupVo fileGroupVo = new FileGroupVo();

		result += this.fileMapper.insertFileGroup(fileGroupVo);

		log.info("multiImageUpload -> insertFileGroup insert 성공여부 result : " + result);

		// selectKey 태그에 의해 fileGropuNo가 채워짐
		fileGroupNo = fileGroupVo.getFileGroupNo();

		// MultipartFile[] multipartFiles
		for (MultipartFile multipartFile : multipartFiles) {

			log.info("이미지 파일 명 : " + multipartFile.getOriginalFilename());
			log.info("이미지 크기 : " + multipartFile.getSize());

			// MIME(Multipurpose Internet Mail Extensions) : 문서, 파일 또는 바이트 집합의 성격과 형식. 표준화
			// .jpg / .jpeg의 MIME 타입 : image/jpeg
			log.info("MIME 타입 : " + multipartFile.getContentType());

			// 서버측 업로드 대상 폴더 "C:\\upload"
			log.info("uploadFolder : " + this.beanController.getUploadFolder());

			// 연월일 폴더 생성 설계
			// C:\\upload \\ 2025\\06\\19
			File uploadPath = new File(this.beanController.getUploadFolder(), getFolder());
			// 연월일 폴더 생성 실행
			if (uploadPath.exists() == false) {
				uploadPath.mkdirs();
			}

			// 파일명
			String uploadFileName = multipartFile.getOriginalFilename();

			// 같은 날 같은 이미지 업로드 시 파일 중복 방지 시작----------------
			// java.util.UUID => 랜덤값 생성
			UUID uuid = UUID.randomUUID();

			// 원래의 파일 이름과 구분하기 위해 _를 붙임(sdafjasdlfksadj_개똥이.jpg)
			uploadFileName = uuid.toString() + "_" + uploadFileName;
			// 같은 날 같은 이미지 업로드 시 파일 중복 방지 끝----------------

			log.info("saveFile : " + uploadPath + "\\" + uploadFileName);

			// 파일업로드 설계
			// , : \\ (파일 세퍼레이터)
			// uploadFolder : C:\\upload\\2025\\06\\19 + \\ + asdfljk_개똥이.jpg
			File saveFile = new File(uploadPath, uploadFileName);

			try {
				// 2.파일 복사 실행(설계대로)
				// 스프링파일객체.transferTo(설계)
				multipartFile.transferTo(saveFile);
			} catch (IllegalStateException | IOException e) {
				log.error(e.getMessage());
			}

			// 웹경로
			// getFolder() : 2025\\06\\19
			// getFolder().replace("\\", "/") : 2025/06/19
			// /2025/06/19/sdaflkfdsaj_개똥이.jpg
			pictureUrl = "/" + getFolder().replace("\\", "/") + "/" + uploadFileName;

			// 2. FILE_DETAIL 테이블에 insert(첨부파일의 개수만큼 실행)
			FileDetailVo fileDetailVo = new FileDetailVo();
			fileDetailVo.setFileGroupNo(fileGroupVo.getFileGroupNo());
//			fileDetailVo.setFileId(seq++);// 1 후 2로 증가
			fileDetailVo.setFileOriginalName(multipartFile.getOriginalFilename());
			fileDetailVo.setFileSaveName(uploadFileName);// UUID + "_" + 파일명
			fileDetailVo.setFileSaveLocation(pictureUrl);// /2025/06/19/asdflf_개똥이.jpg
			fileDetailVo.setFileSize(multipartFile.getSize());

			fileDetailVo.setFileExt(multipartFile.getOriginalFilename()
					.substring(multipartFile.getOriginalFilename().lastIndexOf(".") + 1));// jpg(확장자)
			fileDetailVo.setFileMime(multipartFile.getContentType());// MIME 타입
//				 fileDetailVo.setFileFancysize(null);//bytes->MB
			fileDetailVo.setFileSaveDate(null);// sysdate로 처리
			fileDetailVo.setFileDowncount(0);

			log.info("multiImageUpload->fileDetailVO : " + fileDetailVo);
			// FILE_DETAIL 테이블에 insert
			result += this.fileMapper.insertFileDetail(fileDetailVo);
		} // end for
			// 끝 ///
		return fileGroupNo;
	}
	
	// FileGroupNo가 있을때(update할 때)
	public long multiImageUploadUpdate2(MultipartFile[] multipartFiles, Long checkFileGroupNo) {
		long fileGroupNo = 0L;

		String pictureUrl = "";// 웹 경로
		int result = 0;

		fileGroupNo = checkFileGroupNo;

		// MultipartFile[] multipartFiles
		for (MultipartFile multipartFile : multipartFiles) {

			log.info("이미지 파일 명 : " + multipartFile.getOriginalFilename());
			log.info("이미지 크기 : " + multipartFile.getSize());

			log.info("MIME 타입 : " + multipartFile.getContentType());

			// 서버측 업로드 대상 폴더 "C:\\upload"
			log.info("uploadFolder : " + this.beanController.getUploadFolder());

			File uploadPath = new File(this.beanController.getUploadFolder(), getFolder());
			// 연월일 폴더 생성 실행
			if (uploadPath.exists() == false) {
				uploadPath.mkdirs();
			}

			// 파일명
			String uploadFileName = multipartFile.getOriginalFilename();

			// 같은 날 같은 이미지 업로드 시 파일 중복 방지 시작----------------
			// java.util.UUID => 랜덤값 생성
			UUID uuid = UUID.randomUUID();

			// 원래의 파일 이름과 구분하기 위해 _를 붙임(sdafjasdlfksadj_개똥이.jpg)
			uploadFileName = uuid.toString() + "_" + uploadFileName;
			// 같은 날 같은 이미지 업로드 시 파일 중복 방지 끝----------------

			log.info("saveFile : " + uploadPath + "\\" + uploadFileName);

			// 파일업로드 설계
			// , : \\ (파일 세퍼레이터)
			// uploadFolder : C:\\upload\\2025\\06\\19 + \\ + asdfljk_개똥이.jpg
			File saveFile = new File(uploadPath, uploadFileName);

			try {
				// 2.파일 복사 실행(설계대로)
				// 스프링파일객체.transferTo(설계)
				multipartFile.transferTo(saveFile);
			} catch (IllegalStateException | IOException e) {
				log.error(e.getMessage());
			}

			// 웹경로
			// getFolder() : 2025\\06\\19
			pictureUrl = "/" + getFolder().replace("\\", "/") + "/" + uploadFileName;

			// 2. FILE_DETAIL 테이블에 insert(첨부파일의 개수만큼 실행)
			FileDetailVo fileDetailVo = new FileDetailVo();
			
			fileDetailVo.setFileGroupNo(fileGroupNo);
//			fileDetailVo.setFileId(seq++);// 1 후 2로 증가
			fileDetailVo.setFileOriginalName(multipartFile.getOriginalFilename());
			fileDetailVo.setFileSaveName(uploadFileName);// UUID + "_" + 파일명
			fileDetailVo.setFileSaveLocation(pictureUrl);// /2025/06/19/asdflf_개똥이.jpg
			fileDetailVo.setFileSize(multipartFile.getSize());

			fileDetailVo.setFileExt(multipartFile.getOriginalFilename()
					.substring(multipartFile.getOriginalFilename().lastIndexOf(".") + 1));// jpg(확장자)
			fileDetailVo.setFileMime(multipartFile.getContentType());// MIME 타입
//				 fileDetailVo.setFileFancysize(null);//bytes->MB
			fileDetailVo.setFileSaveDate(null);// sysdate로 처리
			fileDetailVo.setFileDowncount(0);

			log.info("multiImageUpload->fileDetailVO : " + fileDetailVo);
			// FILE_DETAIL 테이블에 insert
			result += this.fileMapper.insertFileDetail(fileDetailVo);
		} // end for
			// 끝 ///
		return fileGroupNo;
	}

	// 년/월/일 폴더 생성
	public String getFolder() {
		// 2025-06-18 형식(format) 지정
		// 간단한 날짜 형식
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		// 날짜 객체 생성(java.util패키지)
		Date date = new Date();
		String str = sdf.format(date);
		// 2025-06-18 -> 윈도 경로
		return str.replace("-", File.separator);
	}

}
