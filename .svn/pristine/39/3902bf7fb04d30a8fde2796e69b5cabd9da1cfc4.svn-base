package kr.or.ddit.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.or.ddit.mapper.CourseRegistrationMapper;
import kr.or.ddit.service.CourseRegistrationService;
import kr.or.ddit.vo.CourseVo;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class CourseRegistrationServiceImpl implements CourseRegistrationService {
	
	@Autowired
	private CourseRegistrationMapper courseRegistrationMapper;

	@Override
	public String getCurrentSemester() {
		return courseRegistrationMapper.getCurrentSemester();
	}

	@Override
	@Transactional
	public int courseRegistrationInsert(Long userId, String semester, List<String> subCodes, List<String> lecIds) {
		
		log.info("CourseRegistrationServiceImpl -> userId : " + userId);
		log.info("CourseRegistrationServiceImpl -> semester : " + semester);
		log.info("CourseRegistrationServiceImpl -> subCodes : " + subCodes);
		log.info("CourseRegistrationServiceImpl -> lecIds : " + lecIds);
		
		int result = 0;
		// 두 리스트 크기가 같다고 가정
		for(int i = 0; i < subCodes.size(); i++) {
			String subCode = subCodes.get(i);
			String lecId = lecIds.get(i);
			
			result += courseRegistrationMapper.insertOne(userId, semester, subCode, lecId);
			log.info("CourseRegistrationServiceImpl -> inserted subCode: {}, lecId: {}, result: {}", subCode, lecId, result);
		}
		
		return result;
	}

	@Override
	public List<CourseVo> taskingLecture(Map<String, Object> params) {
		return courseRegistrationMapper.taskingLecture(params);
	}

	@Override
	public int taskingLectureCnt(Map<String, Object> params) {
		return courseRegistrationMapper.taskingLectureCnt(params);
	}

	@Override
	public List<CourseVo> findByStatusPaged(Map<String, Object> param) {
		return courseRegistrationMapper.findByStatusPaged(param);
	}

	@Override
	public CourseVo myLectureDetail(CourseVo vo) {
		return courseRegistrationMapper.myLectureDetail(vo);
	}

	@Override
	public int taskingLectureProfessorCnt(Map<String, Object> params) {
		return courseRegistrationMapper.taskingLectureProfessorCnt(params);
	}

	@Override
	public List<CourseVo> findByStatusPagedProfessor(Map<String, Object> param) {
		return courseRegistrationMapper.findByStatusPagedProfessor(param);
	}

	@Override
	public CourseVo myLectureDetailProfessor(String lecId) {
		return courseRegistrationMapper.myLectureDetailProfessor(lecId);
	}

	@Override
	public void updateEnrStatusToTasking() {
		int result = this.courseRegistrationMapper.updateEnrStatusToTasking();
		log.info("updateEnrStatusToTasking -> result : " + result);
	}
	
}
