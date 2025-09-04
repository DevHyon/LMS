package kr.or.ddit.service;

import java.util.List;
import java.util.Map;

import kr.or.ddit.vo.DeptVo;

public interface DeptService {
	
	// 학과 중복 검색
	public int deptSearch(String deptCode);
	
	// 학과 등록
	public int deptInsertForm(DeptVo deptVo);

	// 학과 리스트 가져오기
	public List<DeptVo> getSubjectTypes();

	// 학과 목록(전체)
	public List<DeptVo> deptList(Map<String, Object> param);

	// 학과 전체 데이터 수 조회
	public int boardCount();

	// 모든 학과와, 그 학과에 속한 모든 과목 조회
	public List<DeptVo> getDeptWithSubjects();

}
