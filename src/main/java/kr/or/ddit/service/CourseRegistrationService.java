package kr.or.ddit.service;

import java.util.List;
import java.util.Map;

import kr.or.ddit.vo.CourseVo;

public interface CourseRegistrationService {
	
	// 현재학기 가져오기(2025-2)
	public String getCurrentSemester();

	// 수강신청 등록
	public int courseRegistrationInsert(Long userId, String semester, List<String> subCodes, List<String> lecIds);

	// 수강현황 리스트 가져오기
	public List<CourseVo> taskingLecture(Map<String, Object> params);
	
	// 수강현황 리스트 갯수(학생용)
	public int taskingLectureCnt(Map<String, Object> params);
	
	// 수강현황 리스트 가져오기 + 페이징 처리 추가
	public List<CourseVo> findByStatusPaged(Map<String, Object> param);

	// 나의 수강현황 상세화면
	public CourseVo myLectureDetail(CourseVo vo);
	
	// 수강현황 리스트 갯수(교수용)
	public int taskingLectureProfessorCnt(Map<String, Object> params);
	
	// 수강현황 리스트 가져오기 + 페이징 처리 추가(교수용)
	public List<CourseVo> findByStatusPagedProfessor(Map<String, Object> param);

	// 나의 수강현황 상세화면(교수용)
	public CourseVo myLectureDetailProfessor(String lecId);
	
	// 수강신청 신청완료된걸 수강중으로 enr_status 업데이트(스케줄러 사용)
	public void updateEnrStatusToTasking();

}
