package kr.or.ddit.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import kr.or.ddit.vo.CourseVo;
import kr.or.ddit.vo.RegistrationResult;

@Mapper
public interface CourseRegistrationMapper {
	
	// 현재학기 가져오기(2025-2)
	public String getCurrentSemester();

	// 수강신청 등록
	public RegistrationResult courseRegistrationInsert(Long userId, String semester, List<String> codes);
	
	// insertOne
	public int insertOne(@Param("userId") Long userId, @Param("semester") String semester, @Param("subCode") String subCode, @Param("lecId") String lecId);

	// 수강현황 강의 가져오기
	public List<CourseVo> taskingLecture(Map<String, Object> params);

	// 수강현황 강의 갯수(학생용)
	public int taskingLectureCnt(Map<String, Object> params);

	// 수강현황 강의 가져오기 + 페이징 처리 추가
	public List<CourseVo> findByStatusPaged(Map<String, Object> param);

	// 나의 수강현황 상세화면
	public CourseVo myLectureDetail(CourseVo vo);

	// 수강현황 강의 갯수(교수용)
	public int taskingLectureProfessorCnt(Map<String, Object> params);
	
	// 수강현황 리스트 가져오기 + 페이징 처리 추가(교수용)
	public List<CourseVo> findByStatusPagedProfessor(Map<String, Object> param);

	// 나의 수강현황 상세화면(교수용)
	public CourseVo myLectureDetailProfessor(String lecId);

	// 메시지 참여자 추가를 위해 강의ID를 통한 수강중인 학생 userId 조회
	public List<Long> findStudentsByLectureId(String lecId);

	// 수강신청 신청완료된걸 수강중으로 enr_status 업데이트(스케줄러 사용)
	public int updateEnrStatusToTasking();

}
