package kr.or.ddit.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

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

@Mapper
public interface LecMapper {

	// 전공 시간표 리스트
	public List<ScheduleVo> majorList();
	
	// 교양 시간표 리스트
	public List<ScheduleVo> cultureList();

	// 강의 등록
	public int lectureInsert(LecVo lecVo);

	// 강의 목록 가져오기
	public List<LecVo> lectureList(Map<String, Object> param);
	
	// 강의 목록(전체)
	public List<LecVo> lectureListAll();
	
	// 강의등록 전에 강의계획서 등록
	public int syllabusInsert(SyllabusVo syllabusVo);

	// 전체 데이터 수 조회
	public int boardCount();

	// 과목별 CRUD 시간표 가져오기
	public String schedule(String lecId);

	// 나의 강의 현황 상세화면 교수 이름 가져오기
	public String professorName(String lecId);

	// DB에서 이 강의의 담당자인지 여부 확인(담당자 일경우 등록버튼 활성화)
	public int isLectureProfessor(String lecId, Long userId);

	// 강의별 공지사항 등록
	public int lecNoticeInsertForm(LecNoticeVo lecNoticeVo);

	// 강의별 공지사항 목록 가져오기
	public List<LecNoticeVo> noticeList(Map<String, Object> param);

	// 강의별 공지사항 전체 데이터 수 조회
	public int lecNoticeCount();

	// 게시글 상세 정보 가져오기
	public LecNoticeVo noticeDetail(String lecId, Long lecNoticeNo);

	// 강의 별 공지사항 상세 페이지 파일첨부 리스트 가져오기
	public List<FileDetailVo> fileList(Long fileGroupNo);

	// 조회수 업데이트
	public int noticeDetailCntUpdate(String lecId, Long lecNoticeNo);

	// 강의 별 공지사항 첨부파일 삭제
	public int deleteFileById(FileDetailVo vo);

	// 강의별 공지사항 수정 폼에서 첨부파일 삭제했을 때 FILE_DETAIL 테이블에서 fileGroupNo 갯수 세기
	public int fileGroupNoCount(long fileGroupNo);

	// 강의별 공지사항 수정 폼에서 첨부파일 삭제했을 때 fileGroupNoCount가 0일 때 FILE_GROUP 테이블에서 fileGroupNo 삭제하기
	public int deleteFileGroupNo(long fileGroupNo);

	// 파일처리 및 강의별 공지사항 수정 처리
	public int lecNoticeFileUpdate(LecNoticeVo lecNoticeVo);

	// 주차별 동영상 파일 처리 및 주차별 동영상 등록
	public int videoInsertForm(LecContentVo lecContentVo);

	// 콘텐츠 전체 리스트 가져오기
	public List<LecContentVo> getLectureContents(String lecId);
	
	// 주차별 동영상 상세 정보 가져오기
	public LecContentVo getVideoDetail(String lecId, Long contentId);
	
	// 진도율 가져오기
	public Integer getproProgessed(Long contentId, Long userId);

	// 진도율 가져오기(return 값이 StuProgressVo)
	public StuProgressVo getproProgess(StuProgressVo stuProgressVo);

	// STUDENT_PROGRESS 테이블에 정보가 있는지 체크
	public StuProgressVo findProgress(StuProgressVo stuProgressVo);

	// 주차별 강의 진도율 저장
	public void insertProgress(StuProgressVo stuProgressVo);

	// 주차별 강의 진도율 업데이트
	public void updateProgress(StuProgressVo stuProgressVo);

	// 주차별 강의 완료여부 Y로 업데이트
	public void updateCompleteYn(StuProgressVo stuProgressVo);

	// 주차별 강의 출석체크 중복 체크
	public int existsAttendance(AttendanceVo attendanceVo);

	// 주차별 강의 출첵 중복 체크 후 없으면 ATTENDANCE 테이블에 INSERT
	public void insertAttendance(AttendanceVo attendanceVo);

	// 주차 번호 가져오기(WebSocket 알림보낼 때 필요)
	public int getWeekNo(String lecId, Long contentId);

	// 강의 리스트 (교수 본인이 담당한 강의) - lecId List로 가져오기
	public List<String> getLectureListByProfessor(Long userId);

	// 교수가 등록한 강의 중 학생이 수강중인 강의만 가져오기 - sub_code
	public List<String> findTaskingSubCodes(List<String> lecIdList);

	// 가져온 sub_code를 한글로 가져오기
	public List<StudentMangeVo> findTaskingSubCodesList(List<String> findTaskingSubCodes);

	// lecId를 이용하여 conent_id 리스트로 가져오기
	public List<Long> contentIdList(String lecId);

	// userId 별, content_id 별로 묶어서 진도율 가져오기
	public List<StudentProgressVo> studentProgressList(List<Long> contentIdList);

	// 신청한 기록이 있는지 검사 있을 시 신청 버튼 안보임
	public int canApplyCheck(Long userId, Long volId);

}
