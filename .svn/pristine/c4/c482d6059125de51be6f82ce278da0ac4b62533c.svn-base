package kr.or.ddit.service;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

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

public interface LecService {
	
	// 전공 시간표 리스트
	public List<ScheduleVo> majorList();

	// 교양 시간표 리스트
	public List<ScheduleVo> cultureList();

	// 강의 목록 가져오기
	public List<LecVo> lectureList(Map<String, Object> param);
	
	// 강의 목록(전체)
	public List<LecVo> lectureListAll();

	// 강의 파일처리
	public int lecFile(LecVo lecVo);
	
	// 강의 등록
	public int lectureInsert(LecVo lecVo);

	// 전체 데이터 수 조회
	public int boardCount();

	// 과목별 CRUD 시간표 가져오기
	public String schedule(String lecId);

	// 나의 강의 현황 상세화면 교수 이름 가져오기
	public String professorName(String lecId);

	// DB에서 이 강의의 담당자인지 여부 확인(담당자 일경우 등록버튼 활성화)
	public boolean isLectureProfessor(String lecId, Long userId);

	// 강의별 공지사항 파일처리
	public int lecNoticeFile(LecNoticeVo lecNoticeVo);

	// 강의별 공지사항 목록 가져오기
	public List<LecNoticeVo> noticeList(Map<String, Object> param);

	// 강의별 공지사항 전체 데이터 수 조회
	public int lecNoticeCount();

	// 게시글 상세 정보 가져오기
	public LecNoticeVo noticeDetail(String lecId, Long lecNoticeNo);

	// 강의 별 공지사항 상세 페이지 파일첨부 리스트 가져오기
	public List<FileDetailVo> fileList(Long fileGroupNo);

	// 강의 별 공지사항 첨부파일 삭제
	public boolean deleteFileById(FileDetailVo vo);

	// 강의별 공지사항 수정 폼에서 첨부파일 삭제했을 때 FILE_DETAIL 테이블에서 fileGroupNo 갯수 세기
	public int fileGroupNoCount(long fileGroupNo);

	// 강의별 공지사항 수정 폼에서 첨부파일 삭제했을 때 fileGroupNoCount가 0일 때 FILE_GROUP 테이블에서 fileGroupNo 삭제하기
	public boolean deleteFileGroupNo(long fileGroupNo);

	// 파일처리 및 강의별 공지사항 수정 처리
	public int lecNoticeFileUpdate(LecNoticeVo lecNoticeVo);

	// 주차별 동영상 파일 처리 및 주차별 동영상 등록
	public int lecContentFile(LecContentVo lecContentVo);

	// 콘텐츠 전체 리스트 가져오기
	public List<LecContentVo> getLectureContents(String lecId);

	// 주차별 동영상 상세 정보 가져오기
	public LecContentVo getVideoDetail(String lecId, Long contentId);

	// 주차별 강의 진도율 저장 Or 업데이트 프로세스
	public void saveOrUpdate(StuProgressVo stuProgressVo);

	// 주차별 강의 출석체크 중복 체크
	public boolean checkAttendance(AttendanceVo attendanceVo);

	// 강의 리스트 (교수 본인이 담당한 강의)
	public List<StudentMangeVo> getLectureListByProfessor(Long userId);

	// lecId가 선택된 경우 학생 출석/진도 조회
	public List<StudentProgressVo> studentProgress(String lecId);

	// 신청한 기록이 있는지 검사 있을 시 신청 버튼 안보임
	public boolean canApplyCheck(Long userId, Long volId);


}
