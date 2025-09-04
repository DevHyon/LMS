package kr.or.ddit.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.or.ddit.mapper.DeptMapper;
import kr.or.ddit.service.DeptService;
import kr.or.ddit.vo.DeptVo;

@Service
public class DeptServiceImpl implements DeptService {
	
	@Autowired
	private DeptMapper deptMapper;

	@Override
	public int deptSearch(String deptCode) {
		return deptMapper.deptSearch(deptCode);
	}

	@Override
	public int deptInsertForm(DeptVo deptVo) {
		return deptMapper.deptInsertForm(deptVo);
	}

	@Override
	public List<DeptVo> getSubjectTypes() {
		return deptMapper.getSubjectTypes();
	}

	@Override
	public List<DeptVo> deptList(Map<String, Object> param) {
		return deptMapper.deptList(param);
	}

	@Override
	public int boardCount() {
		return deptMapper.boardCount();
	}

	@Override
	public List<DeptVo> getDeptWithSubjects() {
		return deptMapper.getDeptWithSubjects();
	}

}
