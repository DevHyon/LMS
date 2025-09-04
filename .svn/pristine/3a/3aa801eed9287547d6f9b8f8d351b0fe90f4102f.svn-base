package kr.or.ddit.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import kr.or.ddit.mapper.FileMapper;
import kr.or.ddit.mapper.LecMapper;
import kr.or.ddit.service.LecService;
import kr.or.ddit.util.UploadController;
import kr.or.ddit.vo.AttendanceVo;
import kr.or.ddit.vo.FileDetailVo;
import kr.or.ddit.vo.LecContentVo;
import kr.or.ddit.vo.LecNoticeVo;
import kr.or.ddit.vo.LecVo;
import kr.or.ddit.vo.ScheduleVo;
import kr.or.ddit.vo.StuProgressVo;
import kr.or.ddit.vo.StudentMangeVo;
import kr.or.ddit.vo.StudentProgressVo;
import kr.or.ddit.vo.SubVo;
import kr.or.ddit.vo.SyllabusVo;
import kr.or.ddit.vo.VolVo;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class LecServiceImpl implements LecService {
	
	private final UploadController uploadController;
	
	@Autowired
	private LecMapper lecMapper;
	
	@Autowired
	private FileMapper fileMapper;
	
	LecServiceImpl(UploadController uploadController) {
		this.uploadController = uploadController;
	}

	@Override
	public List<ScheduleVo> majorList() {
		return lecMapper.majorList();
	}

	@Override
	public List<ScheduleVo> cultureList() {
		return lecMapper.cultureList();
	}

	@Override
	public List<LecVo> lectureList(Map<String, Object> param) {
		return lecMapper.lectureList(param);
	}

	@Override
	public List<LecVo> lectureListAll() {
		return lecMapper.lectureListAll();
	}

	@Override
	public int lecFile(LecVo lecVo) {
		MultipartFile[] multipartFiles = lecVo.getUploadFiles();
		log.info("volFile -> multipartFiles : " + multipartFiles);
		int result = 0;
		
		// 첨부파일 없을때는 fileGroupNo 생성안하게 처리
		if(multipartFiles != null && multipartFiles.length > 0) {
			boolean hasRealFile = false;
			
			for(MultipartFile mf : multipartFiles) {
				if(mf != null && !mf.isEmpty()) {
					hasRealFile = true;
					break;
				}
			}
			
			if(hasRealFile) {
				// fileGroupNo insert 및 파일상세테이블에 파일 insert
				long fileGroupNo = this.uploadController.multiImageUpload(multipartFiles);
				log.info("volFile -> fileGroupNo : " + fileGroupNo);
				
				// fileGroupNo 세팅
				lecVo.setFileGroupNo(fileGroupNo);
				log.info("volFile -> lecVo(fileGroupNo 세팅 후) : " + lecVo);
				
				// 강의등록 전에 강의계획서 등록
				int result1 = this.lecMapper.lectureInsert(lecVo);
				log.info("volFile -> result1 : " + result1);
				if(result1 == 1) result = 1;
			}
		}
		
		return result;
	}

	@Override
	public int lectureInsert(LecVo lecVo) {
		return this.lecMapper.lectureInsert(lecVo);
	}

	@Override
	public int boardCount() {
		return lecMapper.boardCount();
	}

	@Override
	public String schedule(String lecId) {
		return lecMapper.schedule(lecId);
	}

	@Override
	public String professorName(String lecId) {
		return lecMapper.professorName(lecId);
	}

	@Override
	public boolean isLectureProfessor(String lecId, Long userId) {
		boolean isProfessor = false;
		
		int result = lecMapper.isLectureProfessor(lecId, userId);
		if(result == 1) isProfessor = true;
		
		return isProfessor;
	}

	@Override
	public int lecNoticeFile(LecNoticeVo lecNoticeVo) {
		MultipartFile[] multipartFiles = lecNoticeVo.getUploadFiles();
		log.info("lecNoticeFile -> multipartFiles : " + multipartFiles);
		
		// 첨부파일 없을때는 fileGroupNo 생성안하게 처리
		if(multipartFiles != null && multipartFiles.length > 0) {
			boolean hasRealFile = false;
			
			for(MultipartFile mf : multipartFiles) {
				if(mf != null && !mf.isEmpty()) {
					hasRealFile = true;
					break;
				}
			}
			
			if(hasRealFile) {
				// fileGroupNo insert 및 파일상세테이블에 파일 insert
				long fileGroupNo = this.uploadController.multiImageUpload(multipartFiles);
				log.info("lecNoticeFile -> fileGroupNo : " + fileGroupNo);
				
				// fileGroupNo 세팅
				lecNoticeVo.setFileGroupNo(fileGroupNo);
				log.info("lecNoticeFile -> lecNoticeVo(fileGroupNo 세팅 후) : " + lecNoticeVo);
				
			}
		}
		
		int result = this.lecMapper.lecNoticeInsertForm(lecNoticeVo);
		log.info("lecNoticeFile -> result : " + result);
		
		
		
		return result;
	}

	@Override
	public List<LecNoticeVo> noticeList(Map<String, Object> param) {
		return lecMapper.noticeList(param);
	}

	@Override
	public int lecNoticeCount() {
		return lecMapper.lecNoticeCount();
	}

	@Override
	public LecNoticeVo noticeDetail(String lecId, Long lecNoticeNo) {
		
		// 조회수 업데이트
		int result = lecMapper.noticeDetailCntUpdate(lecId, lecNoticeNo);
		log.info("lecServiceImpl -> noticeDetail -> result : " + result);
		
		return lecMapper.noticeDetail(lecId, lecNoticeNo);
	}

	@Override
	public List<FileDetailVo> fileList(Long fileGroupNo) {
		return lecMapper.fileList(fileGroupNo);
	}

	@Override
	public boolean deleteFileById(FileDetailVo vo) {
		boolean result = false;
		int result1 = lecMapper.deleteFileById(vo);
		if(result1 == 1) result = true;
		
		return result;
	}

	@Override
	public int fileGroupNoCount(long fileGroupNo) {
		return lecMapper.fileGroupNoCount(fileGroupNo);
	}

	@Override
	public boolean deleteFileGroupNo(long fileGroupNo) {
		boolean result = false;
		int result1 = lecMapper.deleteFileGroupNo(fileGroupNo);
		if(result1 == 1) result = true;
		
		return result;
	}

	@Override
	public int lecNoticeFileUpdate(LecNoticeVo lecNoticeVo) {
		MultipartFile[] multipartFiles = lecNoticeVo.getUploadFiles();
		log.info("volFile -> multipartFiles : " + multipartFiles);
		
		// 첨부파일 없을때는 fileGroupNo 생성 안하게 처리
		if(multipartFiles != null && multipartFiles.length > 0) {
			boolean hasRealFile = false;
			
			for(MultipartFile mf : multipartFiles) {
				if(mf != null && !mf.isEmpty()) {
					hasRealFile = true;
					break;
				}
			}
			
			if(hasRealFile) {
				log.info("hasRealFile!!!!!!!!!!!!!!!!!!!!!!!!");
				
				// 기존에 첨부파일이 DB에 있는지 확인
				Long OrgFileGroupNo = lecNoticeVo.getFileGroupNo();
				log.info("volFileUpdate -> OrgFileGroupNo : " + OrgFileGroupNo);
				
				Long checkFileGroupNo = fileMapper.checkFileGroupNo(OrgFileGroupNo);
				// 기존 첨부파일이 없다면 새로운 FILE_GROUP_NO를 추가하여 첨부파일 업데이트
				if(checkFileGroupNo == null) {
					log.info("checkFileGroupNo가 NULLOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO");
					
					long fileGroupNo = this.uploadController.multiImageUploadUpdate1(multipartFiles);
					log.info("volFile -> fileGroupNo : " + fileGroupNo);
					
					// fileGroupNo 세팅
					lecNoticeVo.setFileGroupNo(fileGroupNo);
					log.info("volFile -> lecNoticeVo(fileGroupNo 세팅 후) : " + lecNoticeVo);
					
				}
				else {
					log.info("checkFileGroupNo가 NULLXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
					// 기존 첨부파일이 있다면 기존의 FILE_GROUP_NO에 FILE_ID를 이어서 추가하여 수정
					long fileGroupNo = this.uploadController.multiImageUploadUpdate2(multipartFiles, checkFileGroupNo);
					log.info("lecNoticeFileUpdate -> fileGroupNo : " + fileGroupNo);
					
					// fileGroupNo 세팅
					lecNoticeVo.setFileGroupNo(fileGroupNo);
					log.info("lecNoticeFileUpdate -> VolVo(fileGroupNo 세팅 후) : " + lecNoticeVo);
				}
				
				
			}
		}
		
		int result = this.lecMapper.lecNoticeFileUpdate(lecNoticeVo);
		log.info("lecNoticeFileUpdate -> result : " + result);
		
		
		
		return result;
	}

	@Override
	public int lecContentFile(LecContentVo lecContentVo) {
		
		MultipartFile[] multipartFiles = lecContentVo.getUploadFiles();
		log.info("lecContentFile -> multipartFile : " + multipartFiles);
		
		// 첨부파일 없을때는 fileGroupNo 생성안하게 처리
		if(multipartFiles != null && multipartFiles.length > 0) {
			boolean hasRealFile = false;
			
			for(MultipartFile mf : multipartFiles) {
				if(mf != null && !mf.isEmpty()) {
					hasRealFile = true;
					break;
				}
			}
			
			if(hasRealFile) {
				// fileGroupNo insert 및 파일상세테이블에 파일 insert
				long fileGroupNo = this.uploadController.multiImageUpload(multipartFiles);
				log.info("lecContentFile -> fileGroupNo : " + fileGroupNo);
				
				// fileGroupNo 세팅
				lecContentVo.setFileGroupNo(fileGroupNo);
				log.info("lecContentFile -> lecContentVo(fileGroupNo 세팅 후) : " + lecContentVo);
			}
		}
		
		int result = this.lecMapper.videoInsertForm(lecContentVo);
		log.info("videoInsertForm -> result : " + result);
		
		return result;
	}

	@Override
	public List<LecContentVo> getLectureContents(String lecId) {
		return this.lecMapper.getLectureContents(lecId);
	}

	@Override
	public LecContentVo getVideoDetail(String lecId, Long contentId) {
		return this.lecMapper.getVideoDetail(lecId, contentId);
	}

	@Override
	public void saveOrUpdate(StuProgressVo stuProgressVo) {
		StuProgressVo existing = this.lecMapper.findProgress(stuProgressVo);
		
		if(existing == null) {
			this.lecMapper.insertProgress(stuProgressVo);
		} else {
			
			// 기존 값보다 크거나 같은 경우만 update(0으로 덮어쓰기 방지)
			if(stuProgressVo.getProProgress() >= existing.getProProgress()) {
				this.lecMapper.updateProgress(stuProgressVo);
			}
		}
		
		if(existing.getProProgress() != null && existing.getProProgress() >= 80) {
			// 주차별 강의 완료여부 Y로 업데이트
			this.lecMapper.updateCompleteYn(stuProgressVo);
		}
		
	}

	@Override
	public boolean checkAttendance(AttendanceVo attendanceVo) {
		
//		lecId=7, contentId=4, userId=0, attDate=null
		LecContentVo video = lecMapper.getVideoDetail(attendanceVo.getLecId(), attendanceVo.getContentId());
		
		Date now = new Date();
		if(now.before(video.getConDueStartDate()) || now.after(video.getConDueEndDate())) {
			return false;	// 출석 인정 기간 아님
		}
		
		// 이미 출석이 됐는지 확인
		int exists = this.lecMapper.existsAttendance(attendanceVo);
		
		if(exists > 0) {
			return false;	// 이미 출석함
		}
		
		this.lecMapper.insertAttendance(attendanceVo);
		
		return true;
	}

	@Override
	public List<StudentMangeVo> getLectureListByProfessor(Long userId) {
		
		// 교수가 등록한 강의 가져오기
		List<String> lecIdList = this.lecMapper.getLectureListByProfessor(userId);
		log.info("getLectureListByProfessor -> lecIdList : " + lecIdList);
		
		// 교수가 등록한 강의 중 학생이 수강중인 강의만 가져오기 - sub_code
		List<String> findTaskingSubCodes = this.lecMapper.findTaskingSubCodes(lecIdList);
		log.info("getLectureListByProfessor -> findTaskingSubCodes : " + findTaskingSubCodes);
		
		// 가져온 sub_code를 한글로 가져오기 - subCode, subName
		List<StudentMangeVo> findTaskingSubCodesList = this.lecMapper.findTaskingSubCodesList(findTaskingSubCodes);
		log.info("getLectureListByProfessor -> findTaskingSubCodesList : " + findTaskingSubCodesList);
		
		return findTaskingSubCodesList;
	}

	@Override
	public List<StudentProgressVo> studentProgress(String lecId) {
		
		// lecId를 이용하여 content_id 리스트로 가져오기
		List<Long> contentIdList = this.lecMapper.contentIdList(lecId);
		log.info("studentProgress -> contentIdList : " + contentIdList);
		
		// userId 별, content_id 별로 묶어서 진도율 가져오기
		List<StudentProgressVo> studentProgressList = this.lecMapper.studentProgressList(contentIdList);
		log.info("studentProgress -> studentProgressList : " + studentProgressList);
		
		return studentProgressList;
	}

	@Override
	public boolean canApplyCheck(Long userId, Long volId) {
		
		int result = this.lecMapper.canApplyCheck(userId, volId);
		
		if(result == 1) return false;
		
		return true;
	}


}























